package com.example.salesanalysis;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;

import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

public class CsvLoader {

    public static List<SalesRecord> load(String fileName) {
        List<SalesRecord> records = new ArrayList<>();

        try {
            Reader in = new InputStreamReader(
                    CsvLoader.class.getClassLoader().getResourceAsStream(fileName)
            );

            Iterable<CSVRecord> csvRecords = CSVFormat.DEFAULT
                    .withHeader()
                    .withSkipHeaderRecord()
                    .parse(in);

            for (CSVRecord row : csvRecords) {
                records.add(new SalesRecord(
                        Integer.parseInt(row.get("orderId")),
                        row.get("region"),
                        row.get("salesPerson"),
                        row.get("product"),
                        Integer.parseInt(row.get("quantity")),
                        Double.parseDouble(row.get("unitPrice")),
                        row.get("orderDate")
                ));
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to load CSV file", e);
        }

        return records;
    }
}
