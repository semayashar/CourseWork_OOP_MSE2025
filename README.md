# ReflectiveDataEngine

ReflectiveDataEngine is a lightweight Java framework that parses delimited flat files into strongly typed Java objects (POJOs) using reflection and annotations, and then validates the populated objects using an extensible validation engine based on the Strategy Pattern.

The project addresses a typical legacy migration scenario where a mainframe system exports large volumes of text-based records in different formats, and writing a dedicated parser for each format is not scalable.

---

## Key Capabilities

* Annotation-driven mapping from flat files to POJOs
* Generic parser with no domain-specific logic
* Runtime reflection for field population
* Pluggable validation engine using the Strategy Pattern
* Clear separation of parsing and validation responsibilities
* No external libraries required (JDK only)

---

## Supported File Types

The framework works with any delimited text file. Example formats used in this project:

* **Transaction Logs** — pipe-delimited (`|`)
* **Customer Updates** — comma-delimited (`,`)
* **Security Audits** — semicolon-delimited (`;`)

Each file format is defined only through annotations on the target POJO class.

---

## Annotations

### Mapping Annotations

* `@FileSource(delimiter)`
  Declares the delimiter used in the source file. Applied at class level.

* `@Column(index, name)`
  Maps a field to a column index in the delimited record.

### Validation Annotations

* `@NotNull(message)` — field must not be null
* `@Regex(pattern, message)` — string value must match a regular expression
* `@Range(min, max, message)` — numeric value must fall within an inclusive range

All annotations use `RetentionPolicy.RUNTIME` and are processed via reflection.

---

## Project Structure

```
src/main/java/com/fintech/reflectivedataengine
├── annotations      # Mapping and validation annotations
├── exceptions       # Custom unchecked exceptions
├── parser           # Generic file parser
├── validation       # Validation engine and strategies
├── sample           # Example POJOs
└── DemoApp.java     # Console demonstration

src/test/java/com/fintech/reflectivedataengine
├── parser           # Parser unit tests
└── validation       # Validator unit tests

src/test/resources
├── transactions.txt
├── customers.csv
└── audits.txt
```

---

## Building the Project

### Prerequisites

* Java 17 (LTS)
* Maven 3+

### Compile

```bash
mvn clean compile
```

### Run Unit Tests

```bash
mvn test
```

### Package the Library

```bash
mvn clean package
```

The compiled JAR will be located in the `target/` directory.

---

## Code Coverage

Unit tests are implemented using **JUnit 5** and coverage is measured with **JaCoCo**.

To generate the coverage report:

```bash
mvn test
```

Open the report at:

```
target/site/jacoco/index.html
```

The project achieves over **65% test coverage**, satisfying the assignment requirement.

---

## Javadoc

Public classes and annotations include Javadoc describing their purpose and usage.

To generate API documentation:

```bash
mvn javadoc:javadoc
```

Output location:

```
target/site/apidocs/index.html
```

---

## Sample File Formats

### Transaction Logs (`|`)

```
TX-123456|99.50|2026-01-10
TX-000001|0.01|2026-01-11
```

### Customer Updates (`,`)

```
Alice,alice@example.com,30
Bob,bob@example.com,45
```

### Security Audits (`;`)

```
192.168.1.1;5
10.0.0.2;1
```

---

## Usage Example

### 1. Annotate a POJO

```java
@FileSource(delimiter = ",")
public class CustomerUpdate {

    @Column(index = 0)
    @NotNull(message = "Name is required")
    private String name;

    @Column(index = 1)
    @Regex(pattern = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$",
           message = "Invalid email format")
    private String email;

    @Column(index = 2)
    @Range(min = 0, max = 130)
    private int age;
}
```

### 2. Parse a File

```java
GenericFileParser parser = new GenericFileParser();
List<CustomerUpdate> customers = parser.parse("customers.csv", CustomerUpdate.class);
```

### 3. Validate Parsed Objects

```java
Validator validator = new Validator();
Map<CustomerUpdate, Set<String>> errors = validator.validate(customers);
```

---

## Demo Application

`DemoApp` demonstrates end-to-end usage of the framework:

* parsing multiple file types
* validating the parsed objects
* printing validation results to the console

---

## Design Notes

* The parser is fully generic and independent of domain models
* Validation logic is decoupled using the Strategy Pattern
* Reflection is used only where required
* Error handling is explicit and predictable

---

## Submission

This project is intended to be pushed to GitHub as a complete Maven project, including:

* Source code
* Unit tests
* README documentation
* Javadoc

No external dependencies are required beyond the standard JDK and Maven.
