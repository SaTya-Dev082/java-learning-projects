# Maven practice — Spring Boot project

Run from `java-learning-projects/learning` (the directory containing pom.xml).

```sh
./mvnw --version
./mvnw dependency:tree -DoutputFile=target/maven-lesson/dependencies.txt
./mvnw help:effective-pom -Doutput=target/maven-lesson/effective-pom.xml
./mvnw -Pmaven-lesson verify
```

## Changes and flow

`pom.xml` adds an explicitly selected maven-lesson profile. Surefire includes only MavenLessonTest
in that profile; the test uses JUnit assertions without starting Spring or requiring PostgreSQL.
It proves direct and Builder construction enforce the same validation. Existing *Checks.main()
programs are still run by their lesson scripts, not automatically by Surefire.

The profile also selects LearningApplication as the Spring Boot entry point, avoiding ambiguity
among the many teaching main methods. verify compiles source/tests, runs this JUnit test, creates
the JAR and repackages it as a Boot executable archive. No existing dependency versions changed.

Without this profile the existing Spring context test still runs and needs its database configuration.
The lesson profile is NOT full application/integration verification and is not a reason to bypass
integration tests for release. A successful package does not prove the server starts or the DB works.

## Observed on 2026-12-04

- Wrapper: Maven 3.10.0; runtime JDK 26.0.2.1; Java compilation target 21.
- dependency:tree and effective-pom: succeeded.
- Default verify: compiled main/test source; contextLoads failed while initializing database/JPA;
  Hibernate could not determine dialect from JDBC metadata. This was not hidden or fixed by disabling
  the original test. Configure an appropriate test database before expecting default verify to pass.
- `-Pmaven-lesson verify`: one JUnit test passed, zero errors/failures/skips; executable JAR produced
  at target/learning-0.0.1-SNAPSHOT.jar. Server execution was not tested.

## What to inspect

In dependencies.txt, find PostgreSQL runtime scope, test starters and transitive libraries.
In effective-pom.xml, inspect inherited version/plugin configuration. The command above uses the
default model; add `-Pmaven-lesson` if you want to inspect the activated practice profile.
Reports/JARs under target are generated, ignored and not committed.

Key distinctions: dependencyManagement manages versions, dependencies adds libraries; dependency
is application/test code, plugin runs build work; Wrapper selects Maven, not the JDK; package runs
preceding default lifecycle phases; clean is a separate lifecycle; deploy publishes an artifact,
not a running server. No install/deploy or application startup was performed here.
