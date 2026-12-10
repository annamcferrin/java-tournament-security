# Java Tournament Management & Secure Coding

**Author:** Anna McFerrin

## Project Overview

A Java command-line application that reads NIT tournament
team information from a CSV file and allows users to
display participating teams and look up team details.

This project was later revisited to identify security
vulnerabilities and implement defensive programming
practices through AI-assisted security analysis and
manual code improvements.

## Technologies Used

- Java
- Object-Oriented Programming
- HashMap
- ArrayList
- CSV File Processing
- Exception Handling
- Secure Coding
- AI-Assisted Security Analysis

## Application Features

- Display tournament teams
- Search for individual teams
- View team, conference, coach, and seed information
- Load tournament data from a CSV file

## Security Improvements

| Original Weakness | Implemented Improvement |
|---|---|
| Missing input validation | Added field validation |
| Improper CSV handling | Added column-count validation |
| Unsafe resource management | Implemented try-with-resources |
| Unhandled file errors | Added exception handling |
| Duplicate record overwriting | Added HashMap duplicate checks |
| Improper menu validation | Implemented exact command matching |
| Unvalidated search input | Added input length and empty-value checks |

## Repository Structure

- `original/` - Original Java application
- `improved/` - Security-enhanced Java application
- `data/` - Tournament CSV dataset

## Running the Application

Java JDK is required.

### Original Version

From the repository root:

```bash
javac -d build/original original/Team.java original/TournamentMap.java
cd data
java -cp ../build/original TournamentMap
```

### Improved Version

From the repository root:

```bash
javac -d build/improved improved/Team.java improved/TournamentMap.java
cd data
java -cp ../build/improved TournamentMap
```

## Testing

Both versions were compiled and executed successfully.
The improved version was tested for valid menu commands,
invalid commands, and empty team lookup input.

## Security Analysis

The original application was evaluated using AI-assisted
security analysis. I manually implemented security
improvements and conducted a second AI-assisted analysis
to evaluate the effectiveness of the changes and identify
remaining weaknesses.

## Key Takeaways

This project strengthened my understanding of secure
software development, input validation, data integrity,
resource management, and defensive programming.

It also demonstrated how AI can support security analysis
while requiring human evaluation and implementation.

## Academic Context

Developed as an academic programming project and later
enhanced through cybersecurity coursework at the
University of North Alabama.

## Portfolio

[Anna McFerrin | Professional Portfolio](https://annamcferrin.github.io/)