# Sales Analysis (Streams & Functional Programming)

This project performs analytical operations on CSV sales data using Java Streams,
lambda expressions, and functional programming.

## Features
- Load CSV using Apache Commons CSV  
- Total sales calculation  
- Sales grouped by region  
- Top salesperson  
- Quantity sold by product  
- Average order value  
- Full unit test coverage (JUnit 5)

## Build & Run

```bash
mvn clean install
java -jar target/sales-analysis-1.0.0.jar


==== SALES ANALYSIS ====
Total Sales: $899.2

Sales by Region:
North => $499.8
South => $199.9
East => $199.5

Top Salesperson: Alex

Quantity Sold by Product:
Widget => 14
Gadget => 12
Gizmo => 3

Average Order Value: $149.87


sales-analysis/
 ├── src/
 │   ├── main/
 │   │   ├── java/com/example/salesanalysis/
 │   │   │   ├── SalesRecord.java
 │   │   │   ├── CsvLoader.java
 │   │   │   ├── SalesAnalysisService.java
 │   │   │   ├── SalesAnalysisApp.java
 │   │   └── resources/sales.csv
 │   └── test/java/com/example/salesanalysis/
 │       └── SalesAnalysisServiceTest.java
 ├── pom.xml
 └── README.md


Technologies Used:

        Java 17+

        Maven

        Apache Commons CSV

        JUnit 5

        Streams API

