# Enterprise Appointment Management System (Java EE)

A multi-tier Java Enterprise Edition (Java EE) web application using Enterprise JavaBeans (EJB) and a Web Application (WAR) tier for managing appointments, users, payments, ratings, and reports.

## Architecture & Modules
- **EJB Business & Persistence Layer (`AMC_WebApplication-ejb/src/java/model/`):**
  - JPA Entities & Session Bean Facades: `MyAppointment` / `MyAppointmentFacade`, `MyUser` / `MyUserFacade`, `Payment` / `PaymentFacade`, `Rating` / `RatingFacade`, `Report` / `ReportFacade`, and `AbstractFacade`
  - Persistence configuration: `AMC_WebApplication-ejb/src/conf/persistence.xml`
- **Web Tier (`AMC_WebApplication-war/`):** Web presentation layer
- **Enterprise Application (`AMC_WebApplication/`):** EAR packaging and Apache Ant build script (`build.xml`)

## Tech Stack
- Java EE (EJB, JPA), Apache Ant, NetBeans Enterprise Project
