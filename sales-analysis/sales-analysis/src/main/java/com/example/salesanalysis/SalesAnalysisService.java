package com.example.salesanalysis;

import java.util.*;
import java.util.stream.Collectors;

public class SalesAnalysisService {

    private final List<SalesRecord> records;

    public SalesAnalysisService(List<SalesRecord> records) {
        this.records = records;
    }

    // 1. Total sales amount
    public double totalSales() {
        return records.stream()
                .mapToDouble(SalesRecord::totalSale)
                .sum();
    }

    // 2. Total sales by region
    public Map<String, Double> salesByRegion() {
        return records.stream()
                .collect(Collectors.groupingBy(
                        SalesRecord::region,
                        Collectors.summingDouble(SalesRecord::totalSale)
                ));
    }

    // 3. Top salesperson by total revenue
    public String topSalesPerson() {
        return records.stream()
                .collect(Collectors.groupingBy(
                        SalesRecord::salesPerson,
                        Collectors.summingDouble(SalesRecord::totalSale)
                ))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("No Data");
    }

    // 4. Total quantity sold by product
    public Map<String, Integer> quantityByProduct() {
        return records.stream()
                .collect(Collectors.groupingBy(
                        SalesRecord::product,
                        Collectors.summingInt(SalesRecord::quantity)
                ));
    }

    // 5. Average order value
    public double averageOrderValue() {
        return records.stream()
                .mapToDouble(SalesRecord::totalSale)
                .average()
                .orElse(0);
    }
}
