# Mock Assessment 001 - Java Fundamentals (Lean Practice)

This mock test is based on the same general flow as your sample: short comprehension plus a few small coding tasks inside a Maven project. It stays lighter on difficulty so you can practice clean syntax, loops, conditionals, arrays, and a bit of OOP.

## Learning Outcomes Assessed

- Version Control
- Low-Level vs High-Level Languages
- Build Tools
- Syntax & Coding
- Object-Oriented Programming (OOP)

## How to Run

```bash
mvn clean test
```

## Project Structure

```text
mock-java-assessment/
├── pom.xml
├── README.md
├── answers.txt
└── src
    ├── main
    │   └── java
    │       └── za
    │           └── co
    │               └── wethinkcode
    │                   ├── MockAssessment.java
    │                   └── BankAccount.java
    └── test
        └── java
            └── za
                └── co
                    └── wethinkcode
                        └── MockAssessmentTest.java
```

## Coding Questions

### Question 1 - `countUppercase(String word)`
Return the number of uppercase letters in the word.

Examples:
- `"JaVa"` -> `2`
- `null` -> `0`

### Question 2 - `fizzMini(int n)`
Return:
- `"FizzBuzz"` if divisible by both 3 and 5
- `"Fizz"` if divisible by 3
- `"Buzz"` if divisible by 5
- otherwise return the number as a string

### Question 3 - `sumArray(int[] numbers)`
Return the total of all values in the array.
If the array is `null`, return `0`.

### Question 4 - `getBankAccountSummary(BankAccount account)`
Return a summary in this format:

```text
Name has R250.50
```

If the account is `null`, return:

```text
No account
```

## Comprehension Questions

Answer these in `answers.txt`.

1. What is version control and why is Git useful in a team?
2. What is the difference between a low-level language and a high-level language?
3. What does Maven do in a Java project?
4. What is a class and what is an object in OOP?
5. What is the difference between a `for` loop and an enhanced `for-each` loop?

## Quick Revision Tip

For a formative test, focus on:
- method signatures
- return types
- `if / else if / else`
- `for` loops
- array iteration
- `null` checks
- basic object creation
- reading what the test expects exactly
