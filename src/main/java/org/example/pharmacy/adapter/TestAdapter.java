package org.example.pharmacy.adapter;

public class TestAdapter {
    public static void main(String[] args) {
        PharmacySystem pharmacySystem = new PharmacySystem();

        LegacyWarehouseSystem legacyWarehouse = new LegacyWarehouseSystem(); // Экземпляр старой системы

        UnifiedDrugRegistry adaptedWarehouse = new WarehouseAdapter(legacyWarehouse); // Создаём адаптер

        System.out.println("Проверка наличия:");
        pharmacySystem.checkAvailability(adaptedWarehouse, "Ибупрофен");

        System.out.println("\nПроверка другого препарата:");
        pharmacySystem.checkAvailability(adaptedWarehouse, "Аспирин");
    }
}