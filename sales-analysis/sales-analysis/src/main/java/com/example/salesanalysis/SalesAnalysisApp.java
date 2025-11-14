package com.example.salesanalysis;

import java.util.List;
import java.util.Map;

public class SalesAnalysisApp {

    public static void main(String[] args) {

        List<SalesRecord> records = CsvLoader.load("sales.csv");
        SalesAnalysisService service = new SalesAnalysisService(records);

        System.out.println("==== SALES ANALYSIS ====");
        System.out.println("Total Sales: $" + service.totalSales());

        System.out.println("\nSales by Region:");
        service.salesByRegion().forEach((region, amount) ->
                System.out.println(region + " => $" + amount)
        );

        System.out.println("\nTop Salesperson: " + service.topSalesPerson());

        System.out.println("\nQuantity Sold by Product:");
        service.quantityByProduct().forEach((prod, qty) ->
                System.out.println(prod + " => " + qty)
        );

        System.out.println("\nAverage Order Value: $" + service.averageOrderValue());
    }
}
