package org.example.pharmacy.adapter;

public class WarehouseAdapter implements UnifiedDrugRegistry {
    private final LegacyWarehouseSystem legacySystem;

    public WarehouseAdapter(LegacyWarehouseSystem legacySystem) {
        this.legacySystem = legacySystem;
    }

    @Override
    public boolean isDrugAvailable(String drugName) {
        System.out.println("Адаптер: Получен запрос на '" + drugName + "'. Делаю обращение к старой системе...");

        int sku = convertNameToSku(drugName); // Преобразует название препарата в артикул
        if (sku == -1) {
            System.out.println("Адаптер: неизвестное название препарата '" + drugName + "'.");
            return false;
        }

        String result = legacySystem.checkStockBySku(sku); // Вызывает метод старой системы


        if (result != null && !result.isEmpty()) { // Преобразует результат старой системы в формат новой системы
            try {
                int quantity = Integer.parseInt(result.split(";")[1]);
                return quantity > 0;
            } catch (Exception e) {
                return false; // Ошибка парсинга
            }
        }

        return false;
    }

    private int convertNameToSku(String drugName) {
        if (drugName.equalsIgnoreCase("Ибупрофен")) {
            return 101;
        }
        if (drugName.equalsIgnoreCase("Парацетамол")) {
            return 205;
        }
        return -1; // Неизвестный препарат
    }
}