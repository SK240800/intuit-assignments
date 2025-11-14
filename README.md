🚀 Intuit Assignments – Java Functional Programming & Multithreading

This repository contains two complete Java projects submitted as part of Intuit Assignment requirements:

1️⃣ Producer–Consumer Multithreading Project
2️⃣ Sales Analysis using Streams, CSV, Aggregations (FP)

Both projects include:

✔ Complete source code
✔ JUnit test cases (where applicable)
✔ CSV input files
✔ Ready-to-run JARs
✔ README instructions
✔ Console output examples
✔ Dockerfile (Producer–Consumer)

📂 Repository Structure
IntuitProject/
│
├── producer-consumer/
│   ├── src/
│   ├── Dockerfile
│   ├── pom.xml
│   └── README.md
│
└── sales-analysis/
    ├── src/
    ├── sales.csv
    ├── pom.xml
    └── README.md

🟦 Assignment 1: Producer–Consumer Pattern (Multithreading)
📘 Overview

This project implements the Producer–Consumer problem using:

synchronized

wait(), notifyAll()

A bounded queue (SharedBuffer)

Two separate threads (Producer & Consumer)

Analysis methods to verify:

Order preserved

All items transferred

Missing elements

📊 Architecture Diagram
          ┌──────────────┐        put()        ┌──────────────┐
          │   Producer    │ ─────────────────▶ │ SharedBuffer │
          └──────────────┘                     └──────────────┘
                    ▲                                  │
                    │                                  │ take()
                    │                                  ▼
          ┌──────────────┐                     ┌──────────────┐
          │   Consumer    │ ◀────────────────── │ SharedBuffer │
          └──────────────┘

🛠 How to Build
mvn clean install

▶ Run with JAR
java -jar target/producer-consumer-1.0.0.jar

==== Running Producer-Consumer Pipeline ====
Source:      [1,2,3,4,5,6,7,8,9,10]
Destination: [1,2,3,4,5,6,7,8,9,10]

Analysis:
All items transferred : true
Order preserved       : true
Missing items         : []

🟧 Assignment 2: Sales Analysis using Java Streams & FP
📘 Overview

This project performs CSV data analysis using:

Java Streams

Functional programming

Lambdas

Apache Commons CSV

Grouping, aggregation, filtering

📂 Features

✔ Total Sales
✔ Sales by Region
✔ Top Salesperson
✔ Quantity Sold per Product
✔ Average Order Value
✔ JUnit tests included

📡 Data Processing Pipeline
sales.csv ──▶ CsvLoader ──▶ List<SalesRecord> ──▶ SalesAnalysisService
                                                    │
                                                    ├── totalSales()
                                                    ├── salesByRegion()
                                                    ├── topSalesPerson()
                                                    ├── quantityByProduct()
                                                    └── averageOrderValue()

🛠 Build & Run
mvn clean install
java -jar target/sales-analysis-1.0.0.jar

===== SALES ANALYSIS =====
Total Sales: $1189.50

Sales by Region:
West => $399.79
South => $149.95
North => $349.87
East => $289.89

Top Salesperson: Sam

Quantity Sold by Product:
Gizmo => 3
Gadget => 12
Widget => 34

Average Order Value: $198.25

🧪 Unit Tests (JUnit 5)

SalesAnalysisServiceTest

Covers:

totalSales()

salesByRegion()

topSalesPerson()

quantityByProduct()

averageOrderValue()

Run tests:

mvn test

🐙 GitHub Deliverables (All Completed)

✔ Public GitHub repo
✔ Complete source code
✔ Unit tests
✔ CSV file
✔ README with setup + sample output
✔ All analysis results printed to console
✔ Dockerfile included for multithreading project


📧 Author
Kiran Adlluru
