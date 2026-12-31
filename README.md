# Park Information System

[Catalogue and status report](https://danlikendy.github.io/spring-project/) · [Java checks](src/test/java/com/amusementpark/controller) · [License](LICENSE)

A Spring Boot MVC application for browsing and maintaining an amusement park catalogue. The original Russian templates retain their existing credits. The English case study covers the search path and a status accounting fix.

## Local setup

Use JDK 17 and Maven 3.9. Run `mvn spring-boot:run` and open [the local application](http://127.0.0.1:8080). Register an ordinary account. Data lives in an in-memory H2 database seeded at startup and disappears when the process stops.

The server binds to loopback. The H2 console is disabled and Spring Security applies CSRF protection. An administrator is created only when PARK_ADMIN_PASSWORD is set before launch with at least 16 characters. Use a unique secret outside version control. Do not reuse earlier demonstration credentials.

## Request flow

- Signed-in users can search, add and edit attractions. Deletion requires the administrator role.
- The catalogue supports name, location, type and status filters. Missing sort keys go last.
- Statistics use the full catalogue and display unknown statuses separately. The demo loads all rows into memory, which limits its use for large catalogues.

## Run the checks

These are standalone Java entry points. In a POSIX shell with the Maven dependency plugin available, run the following from the repository root.

```sh
mvn test-compile dependency:build-classpath -Dmdep.outputFile=target/classpath.txt
CP="target/test-classes:target/classes:$(cat target/classpath.txt)"
for check in OrderCheck StatisticsCheck CatalogCheck
do
  java -cp "$CP" "com.amusementpark.controller.$check" || exit 1
done
```

CatalogCheck starts Spring Data JPA without an HTTP listener. It verifies two water rides ordered by capacity, then checks the full report against the 12 seeded rows. StatisticsCheck uses a separate four-row fixture. These checks do not simulate a signed-in browser.
