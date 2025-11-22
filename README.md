# panache-entity-not-found-repro

This project reproduces an issue on Quarkus 3.29.4 with Hibernate ORM with Panache where
Entities that are mapped super classes (different tables) our discriminated classes (same table)
that use the [repository pattern](https://quarkus.io/guides/hibernate-orm-panache#solution-2-using-the-repository-pattern)
with the base class as the repository's value type lead:

    IllegalState Entity '...' was not found. Did you forget to annotate your Panache Entity classes with '@Entity'?

On Quarkus 3.28.4 or earlier this issue does not occur.

## How to run

To test against mapped super class run:

    ./mvnw clean test -Dtest=mvn clean test -Dtest=SuperClassEntityServiceTest

Test will fail, but on 3.28.4 or earlier it will pass:

    ./mvnw clean test -Dtest=mvn clean test -Dtest=SuperClassEntityServiceTest -Dquarkus.platform.version=3.28.4


To test against discriminated entities run:

    ./mvnw clean test -Dtest=DiscriminatedEntityServiceTest

Test will fail, but on 3.28.4 or earlier it will pass:

    ./mvnw clean test -Dtest=DiscriminatedEntityServiceTest -Dquarkus.platform.version=3.28.4
