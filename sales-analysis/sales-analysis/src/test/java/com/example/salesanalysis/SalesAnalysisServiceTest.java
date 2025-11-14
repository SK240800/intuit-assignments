package com.example.salesanalysis;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

public class SalesAnalysisServiceTest {

    private SalesAnalysisService service;

    @BeforeEach
    void setup() {
        List<SalesRecord> records = List.of(
                new SalesRecord(1, "North", "Alex", "Widget", 10, 10.0, "2024-01-01"),
                new SalesRecord(2, "South", "John", "Gadget", 5, 20.0, "2024-01-02"),
                new SalesRecord(3, "North", "Alex", "Gizmo", 3, 30.0, "2024-01-02")
        );
        service = new SalesAnalysisService(records);
    }

    @Test
    void testTotalSales() {
        Assertions.assertEquals(10*10 + 5*20 + 3*30, service.totalSales());
    }

    @Test
    void testSalesByRegion() {
        Map<String, Double> result = service.salesByRegion();
        Assertions.assertEquals(10*10 + 3*30, result.get("North"));
        Assertions.assertEquals(5*20, result.get("South"));
    }

    @Test
    void testTopSalesPerson() {
        Assertions.assertEquals("Alex", service.topSalesPerson());
    }

    @Test
    void testQuantityByProduct() {
        Map<String, Integer> result = service.quantityByProduct();
        Assertions.assertEquals(10, result.get("Widget"));
        Assertions.assertEquals(5, result.get("Gadget"));
        Assertions.assertEquals(3, result.get("Gizmo"));
    }

    @Test
    void testAverageOrderValue() {
        Assertions.assertEquals((100 + 100 + 90) / 3.0, service.averageOrderValue());
    }
}
