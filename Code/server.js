require('dotenv').config();
const express = require('express');
const mysql = require('mysql2/promise');
const bcrypt = require('bcryptjs');
const path = require('path');

const app = express();
const PORT = Number(process.env.PORT || 2004);
const db = mysql.createPool({
  host: process.env.DB_HOST || 'localhost', port: Number(process.env.DB_PORT || 3306),
  user: process.env.DB_USER || 'root', password: process.env.DB_PASSWORD || '',
  database: process.env.DB_NAME || 'stitchperfect', waitForConnections: true, connectionLimit: 10
});
const asyncRoute = (handler) => (req, res, next) => Promise.resolve(handler(req, res, next)).catch(next);
const clean = (value) => typeof value === 'string' ? value.trim() : value;
const required = (fields, body) => fields.filter((field) => !clean(body[field]));

app.use(express.json());
app.use(express.urlencoded({ extended: true }));
app.use(express.static(path.join(__dirname, 'public')));
app.get('/', (_req, res) => res.sendFile(path.join(__dirname, 'public', 'login.html')));
app.get('/health', asyncRoute(async (_req, res) => { await db.query('SELECT 1'); res.json({ ok: true }); }));

app.post('/api/auth/login', asyncRoute(async (req, res) => {
  const { email, password } = req.body;
  if (!email || !password) return res.status(400).json({ message: 'Email and password are required.' });
  const [rows] = await db.execute('SELECT id, full_name, email, password_hash, role, worker_id FROM users WHERE email=? AND is_active=1', [clean(email).toLowerCase()]);
  if (!rows.length || !(await bcrypt.compare(password, rows[0].password_hash))) return res.status(401).json({ message: 'Invalid email or password.' });
  const user = rows[0];
  res.json({ user: { id: user.id, name: user.full_name, email: user.email, role: user.role, workerId: user.worker_id } });
}));

app.get('/api/customers', asyncRoute(async (req, res) => {
  const search = clean(req.query.search || '');
  const [rows] = await db.execute(search ? 'SELECT * FROM customers WHERE mobile LIKE ? OR full_name LIKE ? ORDER BY created_at DESC' : 'SELECT * FROM customers ORDER BY created_at DESC', search ? [`%${search}%`, `%${search}%`] : []);
  res.json(rows);
}));
app.post('/api/customers', asyncRoute(async (req, res) => {
  const missing = required(['fullName', 'mobile'], req.body); if (missing.length) return res.status(400).json({ message: `${missing.join(', ')} is required.` });
  const [result] = await db.execute('INSERT INTO customers (full_name,mobile,email,address,city,gender,date_of_birth) VALUES (?,?,?,?,?,?,?)', [clean(req.body.fullName), clean(req.body.mobile), clean(req.body.email) || null, clean(req.body.address) || null, clean(req.body.city) || null, clean(req.body.gender) || null, req.body.dateOfBirth || null]);
  const [rows] = await db.execute('SELECT * FROM customers WHERE id=?', [result.insertId]); res.status(201).json(rows[0]);
}));
app.put('/api/customers/:id', asyncRoute(async (req, res) => {
  const missing = required(['fullName', 'mobile'], req.body); if (missing.length) return res.status(400).json({ message: `${missing.join(', ')} is required.` });
  const [result] = await db.execute('UPDATE customers SET full_name=?,mobile=?,email=?,address=?,city=?,gender=?,date_of_birth=? WHERE id=?', [clean(req.body.fullName), clean(req.body.mobile), clean(req.body.email) || null, clean(req.body.address) || null, clean(req.body.city) || null, clean(req.body.gender) || null, req.body.dateOfBirth || null, req.params.id]);
  if (!result.affectedRows) return res.status(404).json({ message: 'Customer not found.' }); res.json({ message: 'Customer updated.' });
}));

app.get('/api/workers', asyncRoute(async (_req, res) => { const [rows] = await db.execute('SELECT * FROM workers WHERE is_active=1 ORDER BY full_name'); res.json(rows); }));
app.post('/api/workers', asyncRoute(async (req, res) => {
  const missing = required(['fullName', 'mobile'], req.body); if (missing.length) return res.status(400).json({ message: `${missing.join(', ')} is required.` });
  const [result] = await db.execute('INSERT INTO workers (full_name,mobile,address,specialization) VALUES (?,?,?,?)', [clean(req.body.fullName), clean(req.body.mobile), clean(req.body.address) || null, clean(req.body.specialization) || null]);
  const [rows] = await db.execute('SELECT * FROM workers WHERE id=?', [result.insertId]); res.status(201).json(rows[0]);
}));

app.get('/api/orders', asyncRoute(async (req, res) => {
  const { status, workerId, customer } = req.query, conditions = [], values = [];
  if (status) { conditions.push('o.status=?'); values.push(status); } if (workerId) { conditions.push('o.worker_id=?'); values.push(workerId); }
  if (customer) { conditions.push('(c.mobile LIKE ? OR CAST(c.id AS CHAR)=?)'); values.push(`%${customer}%`, customer); }
  const [rows] = await db.execute(`SELECT o.*,c.full_name customer_name,c.mobile customer_mobile,w.full_name worker_name,m.measurement_text FROM orders o JOIN customers c ON c.id=o.customer_id LEFT JOIN workers w ON w.id=o.worker_id LEFT JOIN measurements m ON m.order_id=o.id ${conditions.length ? `WHERE ${conditions.join(' AND ')}` : ''} ORDER BY o.created_at DESC`, values); res.json(rows);
}));
app.post('/api/orders', asyncRoute(async (req, res) => {
  const { mobile, dressType, deliveryDate, quantity, pricePerUnit, measurementText, workerId } = req.body;
  if (!mobile || !dressType || !deliveryDate || !quantity || pricePerUnit === undefined) return res.status(400).json({ message: 'Mobile, dress, delivery date, quantity and price are required.' });
  const [customers] = await db.execute('SELECT id FROM customers WHERE mobile=?', [clean(mobile)]); if (!customers.length) return res.status(404).json({ message: 'Customer not found. Enrol the customer first.' });
  const amount = Number(quantity) * Number(pricePerUnit), connection = await db.getConnection();
  try { await connection.beginTransaction(); const [result] = await connection.execute("INSERT INTO orders (customer_id,worker_id,garment_type,quantity,price_per_unit,total_amount,delivery_date,status) VALUES (?,?,?,?,?,?,?,'pending')", [customers[0].id, workerId || null, clean(dressType), Number(quantity), Number(pricePerUnit), amount, deliveryDate]); if (measurementText) await connection.execute('INSERT INTO measurements (order_id,measurement_text) VALUES (?,?)', [result.insertId, clean(measurementText)]); await connection.commit(); res.status(201).json({ id: result.insertId, orderNumber: `SP-${result.insertId}`, totalAmount: amount }); } catch (error) { await connection.rollback(); throw error; } finally { connection.release(); }
}));
app.patch('/api/orders/:id/status', asyncRoute(async (req, res) => {
  if (!['pending','in_progress','ready','delivered','cancelled'].includes(req.body.status)) return res.status(400).json({ message: 'Invalid order status.' });
  const [result] = await db.execute('UPDATE orders SET status=? WHERE id=?', [req.body.status, req.params.id]); if (!result.affectedRows) return res.status(404).json({ message: 'Order not found.' }); res.json({ message: 'Order status updated.' });
}));
app.get('/api/dashboard', asyncRoute(async (_req, res) => {
  const [[customers]] = await db.execute('SELECT COUNT(*) count FROM customers'), [[orders]] = await db.execute("SELECT COUNT(*) count FROM orders WHERE status NOT IN ('delivered','cancelled')"), [[ready]] = await db.execute("SELECT COUNT(*) count FROM orders WHERE status='ready'"), [[revenue]] = await db.execute("SELECT COALESCE(SUM(total_amount),0) total FROM orders WHERE status='delivered'"); res.json({ customers: customers.count, activeOrders: orders.count, readyProducts: ready.count, deliveredRevenue: revenue.total });
}));
app.get('/api/workers/:id/tasks', asyncRoute(async (req, res) => { const [rows] = await db.execute("SELECT o.*,c.full_name customer_name FROM orders o JOIN customers c ON c.id=o.customer_id WHERE o.worker_id=? AND o.status NOT IN ('delivered','cancelled') ORDER BY o.delivery_date", [req.params.id]); res.json(rows); }));
app.get('/api/reports/ready-products.csv', asyncRoute(async (_req, res) => { const [rows] = await db.execute("SELECT o.id,c.full_name customer,c.mobile,o.garment_type,o.quantity,o.delivery_date,w.full_name worker FROM orders o JOIN customers c ON c.id=o.customer_id LEFT JOIN workers w ON w.id=o.worker_id WHERE o.status='ready'"); const esc = (value) => `\"${String(value ?? '').replaceAll('\"', '\"\"')}\"`; const csv = ['Order ID,Customer,Mobile,Garment,Quantity,Delivery Date,Worker', ...rows.map((r) => [r.id,r.customer,r.mobile,r.garment_type,r.quantity,r.delivery_date,r.worker].map(esc).join(','))].join('\n'); res.setHeader('Content-Type','text/csv'); res.attachment('ready-products.csv').send(csv); }));
app.use((err, _req, res, _next) => { console.error(err); if (err.code === 'ER_DUP_ENTRY') return res.status(409).json({ message: 'That mobile number or email already exists.' }); if (['ECONNREFUSED','ER_ACCESS_DENIED_ERROR','ER_BAD_DB_ERROR'].includes(err.code)) return res.status(503).json({ message: 'Database unavailable. Check .env and import database/schema.sql.' }); res.status(500).json({ message: 'Something went wrong. Please try again.' }); });
app.listen(PORT, () => console.log(`Stitch Perfect running at http://localhost:${PORT}`));
