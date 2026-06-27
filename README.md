# Grade Calculation System

## Description

The Grade Calculation System is a Java console application that calculates a student's average marks and assigns a grade based on predefined grading criteria.

The program accepts the number of subjects and the marks for each subject, validates the input, computes the average, and displays the final grade.

## Features

* Accepts the number of subjects.
* Accepts marks for each subject.
* Validates marks (0–100).
* Calculates the average marks.
* Displays the grade based on the average.
* Uses `BufferedReader` for user input.

## Grade Criteria

| Average Marks | Grade |
| ------------: | :---: |
|      90 – 100 |   A   |
|       80 – 89 |   B   |
|       70 – 79 |   C   |
|       60 – 69 |   D   |
|       35 – 59 |   E   |
|      Below 35 |  Fail |

## Technologies Used

* Java
* BufferedReader
* Arrays
* Loops
* Conditional Statements
* Exception Handling (`IOException`)

## How to Run

1. Compile the program:

   ```
   javac GradeCalculation.java
   ```

2. Run the program:

   ```
   java GradeCalculation
   ```

3. Enter:

   * Number of subjects
   * Marks for each subject

## Example

### Input

```
Enter the no of subjects:
5
Enter marks obtained in subject 1 (out of 100): 90
Enter marks obtained in subject 2 (out of 100): 85
Enter marks obtained in subject 3 (out of 100): 80
Enter marks obtained in subject 4 (out of 100): 95
Enter marks obtained in subject 5 (out of 100): 88
```

### Output

```
Grade: A
```

## Concepts Used

* Arrays
* Input Validation
* Average Calculation
* Conditional Statements (`if-else`)
* Loops
* BufferedReader

## Author

GT
