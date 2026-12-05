# Laboratory Work 12 - Automated Testing

Student: Orynbay Aruzhan
Group: IT1-2408IS
Individual Variant: 4 - ReviewService
Git Branch: lab12

## Automated Testing

Tools:
- JUnit 5
- Mockito and AssertJ
- Spring MockMvc
- Spring Data JPA
- Testcontainers with PostgreSQL
- JaCoCo

Final command:
./mvnw clean verify

Final results:
- Tests run: 21
- Failures: 0
- Errors: 0
- Skipped: 0
- BUILD SUCCESS

## Individual Variant 4

The ReviewService tests cover:
- Successful review creation
- Duplicate review rejection
- Rating validation
- Repository interactions
- Additional service methods

JPA tests verify review persistence
and sorting by rating.

## JaCoCo Coverage

Before additional ReviewService tests:
- Reviews instruction coverage: 84%
- Reviews branch coverage: 66%

After the first additional test:
- Reviews instruction coverage: 87%
- Reviews branch coverage: 66%

The final rating validation tests covered
the previously missed exception path.

The conditional statement and exception
in ReviewService.java, lines 19-20,
changed from partial/missed coverage
to fully covered.

Final overall coverage:
- Instructions: 46%
- Branches: 28%

## Docker and Testcontainers

Container engine: Rancher Desktop (Moby)

Docker verification:
docker run --rm hello-world

Result: Hello from Docker!

PostgreSQL integration test:
./mvnw -Dtest=BookApiIntegrationTest test

Result:
- Tests run: 1
- Failures: 0
- Errors: 0
- Skipped: 0
- BUILD SUCCESS

The final full Maven build also passed
with no skipped tests.

## Evidence

Screenshots recorded during the laboratory:
- Maven results
- JaCoCo coverage before and after
- ReviewService source coverage
- Docker hello-world
- Testcontainers integration test
- Final Maven BUILD SUCCESS
- GitHub branch lab12

## Conclusion

Automated tests were implemented for the
Spring Boot application, including the
individual ReviewService variant.

The final test suite completed successfully
without failures, errors, or skipped tests.
