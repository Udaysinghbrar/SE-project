# Weekly Progress Journal — Uday Singh (Roll No: 1024160031)

**Project Name:** StitchPerfect (Digital Tailor Shop Management System)  
**Role:** Solo Developer — Frontend Developer, System Designer & Project Coordinator

---

## Week 1 (Aug 3 - Aug 9): Project Ideation & Problem Identification

- Independently analyzed the problems faced by traditional tailor shops in managing customer measurements, orders, and worker coordination.
- Identified issues such as paper-based measurement records, difficulty tracking order progress, and lack of customer visibility.
- Finalized the project concept **StitchPerfect**, a digital management platform designed specifically for tailor shops.
- Defined the primary users of the system: customers, workers, and administrators.
- Outlined the main objectives of digitizing the tailoring workflow and reducing manual work.

---

## Week 2 (Aug 10 - Aug 16): Requirement Analysis & System Planning

- Defined the major functional requirements of StitchPerfect based on the identified problems.
- Planned the main modules including **Order Management, Measurement Management, Worker Console, Admin Panel, and Media Management**.
- Defined the basic workflow for customer orders, measurements, worker task assignment, and order status tracking.
- Planned the overall system structure and identified the frontend and backend technologies required for implementation.
- Started planning the database structure required to store customers, workers, orders, and measurements.

---

## Week 3 (Aug 17 - Aug 23): UI/UX Design & Frontend Planning

- Designed the overall user interface and navigation flow for the StitchPerfect website.
- Planned separate interfaces for customers, workers, and administrators.
- Designed the layout for the **Admin Panel, Worker Console, Measurement Explorer, Order Management, and Delivery sections**.
- Selected **Bootstrap** for creating a responsive and user-friendly frontend interface.
- Planned reusable UI components such as forms, tables, cards, navigation elements, and status indicators.

---

## Week 4 (Aug 24 - Aug 30): Frontend Development

- Started implementing the StitchPerfect frontend based on the planned UI/UX structure.
- Developed the main pages and navigation structure for the application.
- Implemented customer-related interfaces for order and measurement handling.
- Developed the initial **Admin Panel** interface for managing shop operations.
- Created the **Worker Console** interface for displaying worker tasks and order status.
- Worked on responsive layouts to ensure the website functions across different screen sizes.

---

## Week 5 (Aug 31 - Sep 6): Frontend Modules & System Diagrams

- Continued development and refinement of the StitchPerfect frontend.
- Completed major frontend modules including the **Measurement Explorer, Order Management, Worker Console, and Admin Panel**.
- Added interfaces for order delivery and ready-product management.
- Designed and prepared the **Level-0 Context Diagram** to represent the overall StitchPerfect system.
- Created the **Level-1 Data Flow Diagram** showing the major processes and data stores.
- Developed the **Level-3 Data Flow Diagram** to further break down the Order Intake and Measurement process.
- Refined the frontend layout, navigation, forms, and overall user experience.

---

## Week 6 (Sep 7 - Sep 13): Frontend Completion, Prediction Model & Backend Planning
- Completed the major frontend implementation of the StitchPerfect website.
- Finalized the interfaces for customers, workers, and administrators.
- Refined the order and measurement workflows and improved the overall UI consistency.
- Integrated the planned frontend structure with the system design and DFD workflow.
- Developed the Measurement Prediction Model to automatically predict body measurements using height and weight as input parameters.
- Prepared and used a 10,000-row anthropometric dataset containing height, weight, chest, waist, hips, shoulder, sleeve, inseam, and neck measurements for model training.
- Implemented the prediction workflow for automatically estimating required tailoring measurements from the user's height and weight.
- Reviewed the complete frontend implementation and identified areas requiring backend integration.
- Started planning the backend implementation, including API structure, database connectivity, authentication, and data handling.
- Backend development is planned as the next phase of the project.
- Added activity selection diagram
---

## Week 7 (Sep 14 - Sep 20): Backend Development & Authentication

- Set up the Node.js and Express.js backend for StitchPerfect.
- Implemented the application server, static-page delivery, request parsing, and centralized error handling.
- Developed the administrator and worker login workflow with active-user checks.
- Used bcrypt password comparison to avoid storing or comparing plain-text passwords.
- Created API endpoints for customer management, worker management, and dashboard data.
- Defined validation rules and clear error responses for incomplete or invalid requests.

---

## Week 8 (Sep 21 - Sep 27): Database Design & Order Workflow Integration

- Designed and implemented the MySQL database schema for users, customers, workers, orders, and measurements.
- Added primary keys, foreign-key relationships, uniqueness rules, timestamps, and indexes for the main operational records.
- Integrated the frontend with backend APIs for customer enrolment, worker records, and order creation.
- Implemented order assignment, measurement-note storage, delivery dates, and automatic total-amount calculation.
- Used database transactions for order and measurement creation to preserve data consistency.
- Implemented controlled order-status updates for pending, in-progress, ready, delivered, and cancelled orders.

---

## Week 9 (Sep 28 - Oct 4): Reporting, Prediction Support & Functional Testing

- Completed the worker task view so workers can retrieve their assigned active orders by delivery date.
- Added dashboard statistics for customers, active orders, ready products, and delivered-order revenue.
- Implemented ready-product reporting with downloadable CSV export.
- Integrated the measurement-prediction interface as a supporting tool; final measurements remain subject to tailor verification.
- Performed functional testing of login, customer enrolment, order creation, worker task retrieval, status validation, and ready-product export.
- Reviewed validation and error-handling behavior for invalid credentials, missing inputs, unavailable records, and database errors.

---

## Week 10 (Oct 5 - Oct 11): Documentation, Final Review & Submission

- Prepared the final project report covering analysis, design, implementation, testing, deployment architecture, and future scope.
- Compiled the completed Gantt chart and incorporated the project diagrams into the final documentation.
- Prepared the test-case report and recorded the outcomes of the core functional test scenarios.
- Reviewed the end-to-end workflow from customer enrolment through order assignment, production status, ready-product reporting, and delivery.
- Documented local setup instructions, database initialization steps, API routes, and the seeded administrator account for demonstration.
- Finalized the StitchPerfect project for submission.

---

## Week 11 (Oct 12 - Oct 18): Post-Implementation Review & Quality Checks

- Reviewed the completed frontend pages to confirm that navigation, forms, tables, and status displays were consistent.
- Verified the main API routes against the customer, worker, order, dashboard, and reporting workflows.
- Rechecked database relationships and validation rules to ensure that customer, worker, order, and measurement records remained linked correctly.
- Reviewed authentication and error messages for usability during login and data-entry tasks.
- Consolidated the implementation files, database schema, and setup instructions for project demonstration.

---

## Week 12 (Oct 19 - Oct 25): Test-Case Review & Refinement

- Revisited the documented functional test cases for valid and invalid login, customer enrolment, order creation, worker task retrieval, status updates, and ready-product export.
- Checked that order totals, delivery dates, assigned workers, and measurement notes were handled correctly in the order workflow.
- Reviewed the permitted order states to ensure that only pending, in-progress, ready, delivered, and cancelled values are accepted.
- Refined project notes and screenshots used to explain the working modules during review.
- Confirmed that the measurement-prediction feature is presented as an initial estimate and requires tailor verification.

---

## Week 13 (Oct 26 - Nov 1): Report Consolidation & Diagram Verification

- Reviewed the final report for alignment between the requirements, diagrams, implementation, and test cases.
- Verified that the use-case, activity, DFD, class, sequence, collaboration, ER, and deployment diagrams represent the completed system workflow.
- Updated the project-management section with the completed Gantt chart and final phase information.
- Organized the technical documentation to clearly describe the HTML, JavaScript, Express.js, MySQL, and bcrypt-based implementation.
- Reviewed the stated scope, limitations, and possible future enhancements of StitchPerfect.

---

## Week 14 (Nov 2 - Nov 8): Demonstration Preparation & Final Validation

- Prepared the application flow for demonstration, beginning with login and continuing through customer enrolment, order creation, worker assignment, status tracking, and ready-product reporting.
- Checked the local setup procedure, including database initialization, environment configuration, dependency installation, and application startup.
- Verified the seeded administrator account and documented its use for demonstration purposes.
- Reviewed the dashboard metrics and CSV export so that the reporting features could be demonstrated clearly.
- Ensured that project files, diagrams, reports, and source code were organized for final evaluation.

---

## Week 15 (Nov 9 - Nov 15): Final Submission Readiness

- Conducted a final review of the source code, database schema, project report, test-case report, presentation material, and Gantt chart.
- Confirmed that the completed system supports the core tailor-shop workflow from customer record creation to garment delivery tracking.
- Checked that the project documentation includes installation guidance, API coverage, testing outcomes, limitations, and future work.
- Prepared the final project materials for submission and assessment.
- Recorded the project as complete, with future enhancements identified separately from the delivered scope.

---

## Week 16 (Nov 16 - Nov 17): Submission Follow-up & Project Closure

- Performed a final availability check of the submitted reports, diagrams, source code, and database files.
- Retained the project structure and setup documentation so that the system can be demonstrated or extended later.
- Reviewed the completed work against the original objective of digitizing customer measurements, orders, worker coordination, and delivery tracking.
- Closed the journal period on 17 November with StitchPerfect completed and documented.

---

## Current Project Status

| Component | Status |
|---|---|
| Requirements & Planning | ✅ Completed |
| UI/UX Design | ✅ Completed |
| Frontend Development | ✅ Completed |
| System Diagrams | ✅ Completed |
| Backend Development | ✅ Completed |
| Database Integration | ✅ Completed |
| Frontend-Backend Integration | ✅ Completed |
| Testing | ✅ Completed |
| Final Documentation & Submission | ✅ Completed |
