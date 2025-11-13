package org.example.pharmacy.adapter;

public class LegacyWarehouseSystem {
    public String checkStockBySku(int sku) {
        System.out.println("LegacyWarehouse: получен запрос на артикул " + sku);
        if (sku == 101) {
            return "Ибупрофен; 200; 400";
        }
        if (sku == 205) {
            return "Парацетамол; 200; 400";
        }
        return ""; // Препарат не найден
    }
}