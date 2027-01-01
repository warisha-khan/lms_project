
# Library Management System — Maintenance Guide

## Project Overview
This project is a Java-based Library Management System developed using Maven.
It includes library catalogue operations, book issuing, exception handling,
and utility methods.

## Requirements
- JDK 17 or later
- Apache Maven
- Visual Studio Code or another Java IDE

## Build
To clean and build the project, run:

```bash
mvn clean install
```

## Test
To run the project's automated tests, use:

```bash
mvn test
```

## Run
To run the Main class, use:

```bash
java -cp target/classes com.hitms.lms.Main
```

## Generate Javadoc
To generate API documentation, run:

```bash
mvn javadoc:javadoc
```

Open the generated `index.html` file in the Javadoc output folder.

## Notes for Contributors
- Follow Java naming and coding conventions.
- Add accurate Javadoc comments to public classes and methods.
- Keep comments updated whenever code behaviour changes.
- Use clear exception messages when handling errors.
- Run Maven tests after making code changes.
- Review generated Javadocs before submitting changes.

## Version Control
Commit changes with clear and meaningful Git commit messages.
