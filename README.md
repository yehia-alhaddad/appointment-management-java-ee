# Enterprise Appointment Management System (Java EE)

A multi-tier Java Enterprise Edition (Java EE) web application built with Enterprise JavaBeans (EJB), JPA, and a Web Application (WAR) presentation tier for managing appointments, users, payments, ratings, and reporting.

## Architecture & Modules
- **EJB Business & Persistence Layer (`AMC_WebApplication-ejb/`):**
  - JPA Entities & Stateless Session Bean Facades in `src/java/model/`:
    - `MyAppointment` / `MyAppointmentFacade`
    - `MyUser` / `MyUserFacade`
    - `Payment` / `PaymentFacade`
    - `Rating` / `RatingFacade`
    - `Report` / `ReportFacade`
    - `AbstractFacade` (generic CRUD abstraction)
  - Persistence unit configuration in `src/conf/persistence.xml`.
- **Web Presentation Tier (`AMC_WebApplication-war/`):** Servlets/JSP/JSF views and controllers.
- **Enterprise Application Packaging (`AMC_WebApplication/`):** EAR deployment descriptors and Apache Ant build script (`build.xml`).

## Tech Stack
- Java EE (EJB, JPA), Apache Ant, GlassFish / NetBeans Enterprise Project