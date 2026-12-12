<div align="center">

# Film Review Analysis System
### Java Application | Sentiment Analysis & Data Processing

![Java](https://img.shields.io/badge/Java-8B0000?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-B22222?style=for-the-badge&logo=apachemaven&logoColor=white)
![Swing](https://img.shields.io/badge/Java%20Swing-660000?style=for-the-badge)
![Status](https://img.shields.io/badge/Project-Academic-8B0000?style=for-the-badge)

**A desktop application for importing, processing and analysing film reviews through sentiment classification and descriptive statistics.**

</div>

---

## Project Overview

This repository contains an academic Java application developed as part of the Data Science programme at **IPLUSO — Instituto Politécnico da Lusofonia**.

The project focuses on the analysis of film reviews, combining CSV data processing, sentiment categorisation and descriptive statistical analysis through a graphical desktop interface.

The application allows users to import review datasets, organise and filter reviews according to sentiment categories, and generate descriptive summaries to support the interpretation of textual feedback.

The software follows an MVC-oriented architecture, promoting separation of concerns and modular application development.

## Application Features

The application provides several functionalities for managing and analysing film reviews:

- **CSV Import:** Import and process film review datasets from CSV files.
- **Sentiment Analysis:** Organise reviews into sentiment categories.
- **Review Filtering:** Filter and explore reviews according to their classification.
- **Descriptive Statistics:** Generate statistical summaries from review data.
- **Summary Reports:** Present aggregated information to support data interpretation.
- **Graphical Interface:** Interact with the application through a Java Swing desktop interface.

## Application Architecture

The project follows an MVC-oriented structure, separating application responsibilities into different components.

| Component | Responsibility |
|---|---|
| Controller | Coordinates application operations and communication between components. |
| Model | Represents the application's data structures. |
| Repository | Handles data access and organisation. |
| Service | Implements application logic and processing operations. |
| View | Provides the graphical user interface. |
| Interfaces | Defines application contracts and component interactions. |
| Exceptions | Handles application-specific errors. |
| Utils | Contains reusable utility functions. |

This organisation promotes modularity, maintainability and separation of responsibilities.

## Data Processing Workflow

The application follows a workflow designed to transform raw review data into organised and interpretable information.

1. **Data Import:** Load film review data from CSV files.
2. **Data Processing:** Read, organise and process the imported records.
3. **Sentiment Categorisation:** Organise reviews according to sentiment categories.
4. **Data Filtering:** Select and explore specific groups of reviews.
5. **Statistical Analysis:** Calculate descriptive summaries.
6. **Results Presentation:** Display the processed information through the graphical interface.

## Technologies & Tools

| Technology | Purpose |
|---|---|
| Java | Main programming language |
| Java Swing | Desktop graphical user interface |
| Maven | Project and dependency management |
| CSV | Review data storage and import |
| Git | Version control |
| GitHub | Project hosting and collaboration |

## Repository Structure

```text
java-review-analysis/
│
├── src/
│   └── pt/ipluso/saed/
│       ├── controller/
│       ├── exceptions/
│       ├── interfaces/
│       ├── main/
│       ├── model/
│       ├── repository/
│       ├── service/
│       ├── utils/
│       └── view/
│
├── reports/
│   └── technical-report-pt-PT.docx
│
├── pom.xml
├── .gitignore
└── README.md
```

## Skills Demonstrated

- Java Programming
- Object-Oriented Programming (OOP)
- MVC Architecture
- Software Design and Modularity
- SOLID Design Principles
- CSV Data Processing
- Sentiment Classification
- Descriptive Statistical Analysis
- Desktop Application Development
- Java Swing
- Maven Project Management
- Exception Handling

## Project Documentation

The repository includes a technical report documenting the academic project.

**Technical Report:** `reports/technical-report-pt-PT.docx`

The original report is written in European Portuguese (PT-PT).

## Language

The original Java source code and technical documentation are written in **European Portuguese (PT-PT)**.

This README is written in English to make the project accessible to a wider international audience.

## Author

**Melvin Pires**

Data Science Student | IPLUSO — Instituto Politécnico da Lusofonia

Academic Project

---

<div align="center">

### Film Review Analysis System

*🔴 Transforming film reviews into meaningful analytical insights.*

</div>
