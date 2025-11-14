package com.example.salesanalysis;

public record SalesRecord(
        int orderId,
        String region,
        String salesPerson,
        String product,
        int quantity,
        double unitPrice,
        String orderDate
) {
    public double totalSale() {
        return quantity * unitPrice;
    }
}
