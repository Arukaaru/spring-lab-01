# Laboratory Work 12 — Testing Evidence

Student: Orynbay Aruzhan
Group: IT1-2408IS
Branch: lab12

## Maven Verification

Command: ./mvnw clean verify

Result: BUILD SUCCESS
Tests run: 21
Failures: 0
Errors: 0
Skipped: 1

## JaCoCo Coverage

Before additional test:
- Overall line coverage: 43%
- Overall branch coverage: 20%
- Catalogue line coverage: 76%
- Catalogue branch coverage: 37%

After additional test:
- Overall line coverage: 43%
- Overall branch coverage: 22%
- Catalogue line coverage: 76%
- Catalogue branch coverage: 43%

The additional test improved branch coverage in
the catalogue package.

## Docker Limitation

Command: docker --version
Observed result: zsh: command not found: docker

Docker is unavailable in the current environment.
The Testcontainers integration test was skipped.

A successful Testcontainers test would verify
application integration with a real PostgreSQL
database and the Flyway migrations.

## Evidence to Attach

- Maven BUILD SUCCESS screenshot
- JaCoCo coverage before and after
- BookService.java JaCoCo highlighted source view
- Container test limitation

## Variant 4 — Final ReviewService Verification

Final Maven result:
- Tests run: 21
- Failures: 0
- Errors: 0
- Skipped: 1
- BUILD SUCCESS

ReviewService coverage improvement:
- Before additional tests: 84% instructions, 66% branches
- After first extra test: 87% instructions, 66% branches
- Final package instruction coverage: 92.4%
- Final package branch coverage: 100.0%

JaCoCo source evidence:
- Before: ReviewService.java line 19 yellow, line 20 red.
- After: Both lines green.
- Tests reject ratings 0 and 6.

The Testcontainers test remains skipped because Docker
is unavailable. It is not reported as passed.
