# Stitch Perfect backend

This folder now contains an Express API and MySQL-backed persistence for the existing Stitch Perfect pages.

## Start locally

1. Create a local environment file: `cp .env.example .env`, then set your MySQL password.
2. Create the database and tables: `mysql -u root -p < database/schema.sql`.
3. Install dependencies: `npm install`.
4. Start the site: `npm start`.
5. Open `http://localhost:2004`.

The seeded administrator login is `admin@stitchperfect.com` with password `admin123`. Change it before deployment.

## Main API routes

- `POST /api/auth/login` — authenticated sign-in
- `GET`, `POST`, `PUT /api/customers` — customer enrolment and retrieval
- `GET`, `POST /api/workers` — worker management
- `GET`, `POST /api/orders` and `PATCH /api/orders/:id/status` — measurements/orders and workflow state
- `GET /api/dashboard`, `GET /api/workers/:id/tasks` — dashboard data
- `GET /api/reports/ready-products.csv` — ready-product export

The database layer uses parameterized SQL through `mysql2`, and passwords are checked with bcrypt.
