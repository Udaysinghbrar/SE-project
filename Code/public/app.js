(() => {
  window.__backendLogin = true;
  const api = async (url, options = {}) => {
    const response = await fetch(url, { headers: { 'Content-Type': 'application/json', ...(options.headers || {}) }, ...options });
    const body = await response.json().catch(() => ({}));
    if (!response.ok) throw new Error(body.message || 'Request failed.');
    return body;
  };
  const value = (id) => document.getElementById(id)?.value.trim() || '';
  const notice = (message) => window.alert(message);
  const user = JSON.parse(localStorage.getItem('stitchPerfectUser') || 'null');
  document.querySelectorAll('#login-name').forEach((el) => { if (user) el.textContent = user.name; });

  function populateWorkers(select) {
    if (!select) return;
    api('/api/workers').then((workers) => {
      const placeholder = select.querySelector('option')?.outerHTML || '<option value="">Select worker</option>';
      select.innerHTML = placeholder + workers.map((worker) => `<option value="${worker.id}">${worker.full_name}</option>`).join('');
    }).catch(() => {});
  }
  populateWorkers(document.getElementById('workersAssign'));
  populateWorkers(document.getElementById('workerSelect'));
  populateWorkers(document.getElementById('workerFilter'));

  const customerForm = document.getElementById('enrollment-form');
  if (customerForm) {
    let selectedCustomerId = null;
    const save = async () => {
      const data = { fullName: value('custName'), mobile: value('custMobile'), email: value('custEmail'), address: value('custAddress'), city: value('custCity'), gender: value('custGender'), dateOfBirth: value('custDOB') };
      const saved = await api(selectedCustomerId ? `/api/customers/${selectedCustomerId}` : '/api/customers', { method: selectedCustomerId ? 'PUT' : 'POST', body: JSON.stringify(data) });
      selectedCustomerId ||= saved.id; notice(selectedCustomerId ? 'Customer saved successfully.' : 'Customer enrolled successfully.');
    };
    customerForm.querySelectorAll('button').forEach((button) => {
      if (/Enroll Now/i.test(button.textContent)) button.addEventListener('click', () => save().catch((e) => notice(e.message)));
      if (/Edit Data/i.test(button.textContent)) button.addEventListener('click', async () => { try { const rows = await api(`/api/customers?search=${encodeURIComponent(value('custMobile'))}`); if (!rows.length) throw new Error('Customer not found.'); const c = rows[0]; selectedCustomerId = c.id; ['custName','custMobile','custEmail','custAddress','custCity','custGender','custDOB'].forEach((id) => { const key = {custName:'full_name',custMobile:'mobile',custEmail:'email',custAddress:'address',custCity:'city',custGender:'gender',custDOB:'date_of_birth'}[id]; document.getElementById(id).value = c[key] || ''; }); notice('Customer data loaded. Edit fields and select Enroll Now to save.'); } catch (e) { notice(e.message); } });
    });
  }

  const workerForm = document.getElementById('worker-console-form');
  if (workerForm) workerForm.addEventListener('submit', async (event) => { event.preventDefault(); try { await api('/api/workers', { method: 'POST', body: JSON.stringify({ fullName: value('workerName'), mobile: value('mobile'), address: value('address'), specialization: value('specialization') }) }); workerForm.reset(); notice('Worker saved successfully.'); } catch (e) { notice(e.message); } });

  const measurementsForm = document.getElementById('measurements-form');
  if (measurementsForm) {
    const calculate = () => { const total = Number(value('quantity')) * Number(value('pricePerUnit')); document.getElementById('totalBill').value = Number.isFinite(total) ? total.toFixed(2) : ''; };
    ['quantity','pricePerUnit'].forEach((id) => document.getElementById(id)?.addEventListener('input', calculate));
    measurementsForm.querySelectorAll('button').forEach((button) => { if (/Calculate/i.test(button.textContent) && !/Auto/i.test(button.textContent)) button.addEventListener('click', calculate); if (/Save/i.test(button.textContent)) button.addEventListener('click', async () => { try { const order = await api('/api/orders', { method: 'POST', body: JSON.stringify({ mobile: value('mobileNo'), dressType: value('dressType'), deliveryDate: value('deliveryDate'), quantity: value('quantity'), pricePerUnit: value('pricePerUnit'), measurementText: value('measurementsText'), workerId: value('workersAssign') }) }); notice(`Order ${order.orderNumber} saved. Total: ₹${order.totalAmount}`); measurementsForm.reset(); } catch (e) { notice(e.message); } }); });
  }

  const loginForm = document.getElementById('login-form');
  if (loginForm) loginForm.addEventListener('submit', async (event) => { event.preventDefault(); try { const result = await api('/api/auth/login', { method: 'POST', body: JSON.stringify({ email: value('email'), password: value('password') }) }); localStorage.setItem('stitchPerfectUser', JSON.stringify(result.user)); window.location.href = result.user.role === 'worker' ? 'worker-dashboard.html' : 'index.html'; } catch (e) { const error = document.getElementById('error'); error.textContent = e.message; error.style.display = 'block'; } });

  const orderSearch = document.getElementById('mobileSearch');
  const orderResults = document.getElementById('order-results');
  const loadCustomerOrders = async () => { try { const orders = await api(`/api/orders?customer=${encodeURIComponent(orderSearch.value)}`); orderResults.innerHTML = orders.map((o) => `<tr><td style="padding:14px 20px">SP-${o.id}</td><td style="padding:14px 20px">${o.status.replace('_', ' ')}</td><td style="padding:14px 20px">₹ ${o.total_amount}</td><td style="padding:14px 20px">${o.garment_type}</td></tr>`).join('') || '<tr><td colspan="4">No orders found.</td></tr>'; document.getElementById('total-bill-amount').textContent = `₹ ${orders.reduce((sum, o) => sum + Number(o.total_amount), 0)}`; } catch (e) { notice(e.message); } };
  if (orderSearch && orderResults) { orderSearch.addEventListener('change', loadCustomerOrders); [...document.querySelectorAll('button')].find((b) => /Find Orders/i.test(b.textContent))?.addEventListener('click', loadCustomerOrders); }

  const readyTable = document.getElementById('ready-products-results');
  if (readyTable) api('/api/orders?status=ready').then((orders) => { readyTable.innerHTML = orders.map((o) => `<tr><td style="padding:16px 20px">SP-${o.id}</td><td style="padding:16px 20px">${o.garment_type}</td><td style="padding:16px 20px">${o.delivery_date}</td></tr>`).join('') || '<tr><td colspan="3">No ready products.</td></tr>'; }).catch(() => {});
  const explorer = document.getElementById('customerOrders');
  if (explorer) {
    const showOrders = async () => { try { const params = new URLSearchParams(); if (value('orderStatus')) params.set('status', value('orderStatus').replace('in-process', 'in_progress')); if (value('workerFilter')) params.set('workerId', value('workerFilter')); if (explorer.value) params.set('customer', explorer.value); const orders = await api(`/api/orders?${params}`); const card = explorer.closest('main').querySelector('[style*="min-height: 400px"]'); card.innerHTML = `<div style="overflow:auto"><table style="width:100%;border-collapse:collapse"><thead><tr><th>Order</th><th>Customer</th><th>Dress</th><th>Worker</th><th>Status</th><th>Delivery</th></tr></thead><tbody>${orders.map((o) => `<tr><td>SP-${o.id}</td><td>${o.customer_name}</td><td>${o.garment_type}</td><td>${o.worker_name || 'Unassigned'}</td><td>${o.status}</td><td>${o.delivery_date}</td></tr>`).join('') || '<tr><td colspan="6">No orders found.</td></tr>'}</tbody></table></div>`; } catch (e) { notice(e.message); } };
    ['orderStatus','workerFilter'].forEach((id) => document.getElementById(id)?.addEventListener('change', showOrders)); [...document.querySelectorAll('button')].find((b) => /^Fetch$/i.test(b.textContent.trim()))?.addEventListener('click', showOrders); [...document.querySelectorAll('button')].find((b) => /ShowAll/i.test(b.textContent))?.addEventListener('click', () => { document.getElementById('orderStatus').value = ''; document.getElementById('workerFilter').value = ''; explorer.value = ''; showOrders(); });
  }
  document.querySelectorAll('button').forEach((button) => { if (/Export To Excel/i.test(button.textContent)) button.addEventListener('click', () => { window.location.href = '/api/reports/ready-products.csv'; }); });
})();
