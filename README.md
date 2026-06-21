# Run-Length Encoding (RLE) Application

## Overview

This project is a simple Spring Boot console application that performs **Run-Length Encoding (RLE)** on user-provided input strings.

Run-Length Encoding is a lossless data compression technique that replaces consecutive occurrences of the same character with the character followed by the number of repetitions.

### Example

Input:

```text
aaabbc
```

Output:

```text
a3b2c1
```

---

## Features

* Interactive command-line interface
* Case-insensitive encoding
* Input validation
* Graceful error handling
* Spring Boot application structure
* Unit-tested business logic

---

## Requirements

* Java 21+ (or project-specific version)
* Maven 3.9+

---

## Build

To build the project:

```bash
mvn clean install
```

---

## Run

Start the application:

```bash
mvn spring-boot:run
```

or

```bash
java -jar target/ssc-<version>.jar
```

---

## Usage

After starting the application, enter a string containing only alphabetic characters.

Example:

```text
Enter a string to encode (or type EXIT to quit):
aaabbc

Encoded output: a3b2c1
```

To exit:

```text
EXIT
```

---

## Validation Rules

The application currently accepts:

* Uppercase letters (`A-Z`)
* Lowercase letters (`a-z`)

The application rejects:

* Numbers
* Special characters
* Spaces
* Empty input

Example invalid inputs:

```text
abc123
hello!
test value
```

---

## Project Structure

```text
src
├── main
│   ├── java
│   │   └── org.example.ssc
│   │       ├── SscApplication.java
│   │       ├── assignment
│   │       │   ├── constants
│   │       │   └── service
│   │       │       └── RleService.java
│   └── resources
│
└── test
    └── java
        └── org.example.ssc
            └── assignment
                └── service
                    └── RleServiceTest.java
```

---

## Encoding Logic

The encoding algorithm:

1. Converts input to lowercase.
2. Iterates through the characters.
3. Counts consecutive repeated characters.
4. Appends the character and count to the result.
5. Returns the encoded string.

Example:

```text
Input:  AAAbbCCCC
Output: a3b2c4
```

---

## Testing

Run tests using:

```bash
mvn test
```

The test suite covers:

* Valid inputs
* Case-insensitive encoding
* Single-character inputs
* Repeated-character sequences
* Invalid inputs
* Edge cases

---