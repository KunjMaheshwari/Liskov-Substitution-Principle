# Interface Segregation Principle (ISP) - Document Management System

## Overview

This project demonstrates the **Interface Segregation Principle (ISP)**, one of the five SOLID design principles.

The application models different document types such as Text, PDF, and Word documents. Instead of forcing every document to implement all possible operations, the system segregates behaviors into smaller, focused interfaces.

## Problem Statement

In a traditional design, a single `Document` interface may contain methods such as:

```java
open();
print();
send();
```

This forces all document types to implement every method, even when some operations are not applicable.

For example:

- A Text document may support opening and sending but not printing.
- A PDF document may support opening, printing, and sending.
- A future document type might support only a subset of these operations.

This violates the **Interface Segregation Principle** because classes are forced to depend on methods they do not use.

## Solution

The solution is to split the large interface into smaller, role-specific interfaces:

- `Openable`
- `Printable`
- `Sendable`

Each document type implements only the interfaces that represent its actual behavior.

## Project Structure

```text
src/
│
├── Document.java
│
├── Openable.java
├── Printable.java
├── Sendable.java
│
├── TextDocument.java
├── PdfDocument.java
├── WordDocument.java
│
└── Main.java
```

## Class Diagram

```text
                +-------------+
                |  Openable   |
                +-------------+
                      ^
                      |
        +-------------+-------------+
        |                           |
+----------------+      +-------------------+
| TextDocument   |      |   PdfDocument     |
+----------------+      +-------------------+
| open()         |      | open()            |
| send()         |      | print()           |
+----------------+      | send()            |
                        +-------------------+

                +-------------------+
                |   WordDocument    |
                +-------------------+
                | open()            |
                | print()           |
                | send()            |
                +-------------------+
```

## Interfaces

### Openable

```java
public interface Openable {
    void open(String fileName);
}
```

### Printable

```java
public interface Printable {
    void print(String fileName);
}
```

### Sendable

```java
public interface Sendable {
    void send(String fileName);
}
```

## Implementation

### TextDocument

Supports:

- Open
- Send

Does not support printing.

### PdfDocument

Supports:

- Open
- Print
- Send

### WordDocument

Supports:

- Open
- Print
- Send

## Example Usage

```java
public class Main {
    public static void main(String[] args) {

        Openable textDoc = new TextDocument();
        textDoc.open("notes.txt");

        Printable pdfDoc = new PdfDocument();
        pdfDoc.print("report.pdf");

        Printable wordDoc = new WordDocument();
        wordDoc.print("resume.docx");
    }
}
```

## Sample Output

```text
Opening text file: notes.txt
Printing PDF: report.pdf
Printing Word Document: resume.docx
```

## SOLID Principle Demonstrated

### Interface Segregation Principle (ISP)

**Definition:**

> Clients should not be forced to depend upon interfaces that they do not use.

### How This Project Follows ISP

✅ Small and focused interfaces

✅ Classes implement only required behaviors

✅ No unnecessary method implementations

✅ Easier maintenance and extension

### Benefits

- Better code readability
- Improved maintainability
- Reduced coupling
- Easier testing
- Flexible system design
- Supports future document types without modifying existing code

## Future Enhancements

- Add `Scannable` interface
- Add `Editable` interface
- Support cloud document storage
- Introduce document versioning
- Implement document permissions and access control

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- SOLID Principles
- Interface-Based Design

## Author

Kunj Maheshwari

Software Engineer | Java | Automation Testing | Full Stack Development
