# Household Management System

A Spring Boot pet project for managing household activities and distributing responsibilities among family members.

The project demonstrates a structured approach to organizing domain logic: every domain area lives in its own package with normalized naming (lowercase + underscores), which makes the codebase easy to scale and maintain.

## Tech Stack

The project is built on a modern, stable stack:

- **Java 21 (LTS)** — the current Long-Term Support version, combining modern language features with long-term stability.
- **Spring Boot 3.5.6** — the current standard for Java application development. *Note: Spring Boot 3.x requires Java 17 or higher.*
- **Apache Maven** — build automation and dependency management.
- **SLF4J + Logback** — the standard logging stack in the Spring ecosystem.

## Project Structure

The architecture follows the principle of separating responsibilities by functional area. Packages use a unified naming style (`snake_case`), in line with Java conventions for compound names.

- `family.household` — application root (`HouseholdApplication`, shared base classes).
- `family.household.activities_and_tasks` — the core of the system: task management by domain.
- `family.household.activities_and_tasks.external_communications` — interaction with neighbors, utility services and service centers.
- `family.household.activities_and_tasks.family_care` — family care and daily life organization.
- `family.household.activities_and_tasks.financial_management` — budget planning and finances.
- `family.household.activities_and_tasks.household_tasks` — routine household chores.
- `family.household.activities_and_tasks.purchasing_goods` — shopping and supplies.
- `family.household.activities_and_tasks.space_organization` — living space organization.
- `family.household.activities_and_tasks.technical_maintenance` — home maintenance.
- `family.household.family_member` — family member models (`Father`, `Mother`, `Daughter`, `Son`).

## Features

At the current stage, the system discovers all registered task beans via the Spring context and prints a structured catalog of household activity categories:

- **External Communications** — communicating with neighbors, interacting with utility services, organizing moves, resolving legal issues, working with service centers.
- **Family Care** — assisting with studies, medical care, organizing meals, planning leisure activities, psychological support.
- **Financial Management** — budget planning, investing, monitoring expenses, paying utility bills, saving money.
- **Household Tasks** — cleaning of premises, dishwashing, laundry and ironing, maintaining order, organizing storage of things.
- **Purchasing Goods** — clothing and footwear, food products, home goods, household chemicals, household supplies.
- **Space Organization** — arranging storage systems, creating relaxation areas, interior decoration, organizing workspaces, planning living space.
- **Technical Maintenance** — caring for furniture, checking electrical wiring, maintaining plumbing, repairing home appliances, repairing premises.

## How to Run

Make sure you have JDK 21 or higher installed.

1. Build the project:

```bash
mvn clean install
```

2. Run the application:

```bash
mvn spring-boot:run
```

Alternatively, run the `family.household.HouseholdApplication` class from IntelliJ IDEA.

3. Result: the application prints a structured catalog of household activity categories to the console.

## Future Plans

- Assign specific tasks to each family member (`Father`, `Mother`, `Daughter`, `Son`).
- Add a simple CLI or UI to mark tasks as completed.
- Persist tasks to a file or a database.

---

**Author:** Artem ([@Artem53256](https://github.com/Artem53256))
**Status:** In active development

> README also available in Russian: [README_RU.md](README_RU.md)
