# Skills Auditor

Skills Auditor is a JavaFX desktop application for recording and reviewing the skills held by staff in an organisation. It models staff reporting lines, role-based access, skill categories, proficiency levels, notes, and optional skill expiry dates.

## Why I wrote it

I wrote this project in 2021 to explore the trade-offs involved in applying common software design patterns to a JavaFX application. It is deliberately a learning project rather than a production-ready HR system.

The application separates JavaFX controllers, use cases, repositories, and domain objects so that different approaches to responsibility and dependency management can be compared. It demonstrates how patterns can make responsibilities and extension points more explicit, while also showing their costs: more indirection, additional types, string-based command selection, and global state in a relatively small desktop application.

## Features

- Sign in as an administrator, manager, or staff user.
- Add and edit staff records.
- Represent reporting hierarchies and retrieve a manager's reports recursively.
- Create skill categories and skills.
- Assign skills to staff with a level, notes, and an optional expiry date.
- Edit or remove staff skill assignments.
- Filter staff by job role, skill, and skill level.
- Show navigation options according to the signed-in user's system role.

## Built-in accounts

The application starts with three demonstration users. The username field expects the email address.

| Role | Username | Password | Name |
| --- | --- | --- | --- |
| Administrator | `admin@email.com` | `password` | Catherine Curry |
| Manager | `manager@email.com` | `password` | Aaron Aaronson |
| Staff user | `staffuser@email.com` | `password` | Barry Bartworth |

These credentials are for local demonstration only. Passwords are salted and hashed in memory; the seed data intentionally exercises both the PBKDF2 and SHA-512 hashing implementations.

The initial catalogue contains the categories **Office365**, **Programming**, **Testing Tools**, and **Version Control**, and the skills **Word**, **Java**, **JUnit**, and **Git**. No staff skills are assigned initially.

## Architecture and patterns

The code uses a layered structure:

- **JavaFX views and controllers** load FXML screens and translate UI actions into use-case calls.
- **Use cases** represent application operations behind a common `Command` interface.
- **Repositories** isolate domain operations from the data provider.
- **Domain objects** contain the core staff, skill, category, role, and validation logic.
- **Globals** provide application setup, seed data, the current session, and dependency registration.

Patterns explored include:

- **Command and Factory** — controllers obtain use-case commands from `CommandFactory`.
- **Repository** — repository interfaces sit between use cases and the in-memory data provider.
- **Decorator** — role, skill, and skill-level filters can be composed around a staff collection.
- **Composite** — users and their reports form a recursively traversable staff hierarchy.
- **Singleton** — one `InMemoryDatabase` instance owns the application data.
- **Dependency injection / IoC** — application startup constructs repositories and registers them with a small static container.

This implementation also makes the trade-offs visible. The factory uses string keys and returns untyped commands; the IoC container and logged-in user are global static state; decorators copy collections during filtering; and the number of abstractions is high for the size of the application. These choices are useful for comparing patterns, but would merit reconsideration in a production system.

## Technology

- Java
- JavaFX 21 (`javafx.controls` and `javafx.fxml`)
- Gradle Wrapper 8.10.2
- JUnit 5 and Mockito for testing

## Prerequisites

Install a JDK 21 distribution and make sure `JAVA_HOME` points to it. Gradle itself does not need to be installed because the repository includes the Gradle Wrapper.

JDK 21 is recommended because it matches the JavaFX major version used by the project. The commands below are run from the repository root.

Confirm which JVM Gradle is using with `./gradlew --version`. If a much newer, non-LTS JDK is selected, such as JDK 26, Gradle may print native-access warnings even though the build succeeds. Point `JAVA_HOME` to JDK 21 to use the supported configuration and avoid those version-specific warnings.

## Run the application

On macOS or Linux:

```shell
./gradlew run
```

On Windows:

```powershell
.\gradlew.bat run
```

The Gradle application and JavaFX plugins supply the classpath and JavaFX modules. The launcher uses `Start`, which delegates to the JavaFX `Main` application class.

## Build

Compile the project, process resources, run tests, and create the application distribution:

```shell
./gradlew build
```

Useful build outputs include:

- `build/libs/SkillsAuditor-1.0-SNAPSHOT.jar`
- runnable distribution archives under `build/distributions/`
- an unpacked distribution under `build/install/` after running `./gradlew installDist`

To remove generated build output:

```shell
./gradlew clean
```

On Windows, replace `./gradlew` with `.\gradlew.bat` in these commands.

## Tests

The automated suite contains tests covering the domain model and validation, password hashing, seed data and global state, repository implementations, custom exceptions, UUID generation, and application use cases. The tests use JUnit 5 and Mockito, with a JUnit Platform suite and console runner available for IDE use.

Run the complete suite on macOS or Linux with:

```shell
./gradlew test --rerun-tasks
```

On Windows:

```powershell
.\gradlew.bat test
```

Run one test class by supplying its fully qualified class name:

```shell
./gradlew test --tests domain.UserTests
```

Run one test method in the same way:

```shell
./gradlew test --tests domain.UserTests.test01
```

After execution, open `build/reports/tests/test/index.html` for the browsable HTML report. Machine-readable JUnit XML results are written under `build/test-results/test/`. The standard `./gradlew build` command also runs the full suite as part of the build lifecycle.

## Data and persistence

All data is held in an in-memory singleton and seeded each time the process starts. Changes made through the UI are discarded when the application closes. There is no database, file persistence, migration mechanism, transaction handling, or audit history.

This keeps the example focused on application structure and design-pattern trade-offs. Adding a persistent repository implementation behind the existing repository interfaces would be a natural extension.

## Project layout

```text
src/main/java/
├── controllers/    JavaFX controllers and composable staff filters
├── domain/         Users, skills, categories, roles, and value objects
├── exceptions/     Application-specific exceptions
├── general/        JavaFX alert and screen helpers
├── globals/        Seed data, application state, IoC, and in-memory storage
├── repositories/   Repository interfaces and in-memory implementations
├── routers/        Route definitions and FXML navigation
└── useCases/       Commands implementing application operations

src/main/resources/
├── css/            Application styling
└── views/          FXML screens

src/test/java/      JUnit and Mockito automated tests
```

## Scope and limitations

This is a historical learning project and should not be used as a production identity or staff-management system without further work. In particular:

- data is not persisted;
- authorisation is primarily represented in UI navigation rather than a central security boundary;
- session and dependency state are static and process-wide;
- demo passwords are intentionally weak;
- reporting hierarchies do not guard against circular relationships; and
- the application is designed for a single local user, not concurrent access.