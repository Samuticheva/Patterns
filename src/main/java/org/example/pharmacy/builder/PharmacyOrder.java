package org.example.pharmacy.builder;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class PharmacyOrder {
    // Обязательные поля
    private final String orderId;
    private final Map<String, Integer> medications;
    private final boolean isDeliveryRequired;

    // Необязательные поля
    private final Customer customer;
    private final Prescription prescription;
    private final boolean isPrepaid;
    private final String notes;

    private PharmacyOrder(Builder builder) {
        this.orderId = builder.orderId;
        this.medications = builder.medications;
        this.isDeliveryRequired = builder.isDeliveryRequired;
        this.customer = builder.customer;
        this.prescription = builder.prescription;
        this.isPrepaid = builder.isPrepaid;
        this.notes = builder.notes;
    }

    @Override
    public String toString() {
        String meds = medications.entrySet().stream()
                .map(e -> e.getKey() + " (" + e.getValue() + " шт.)")
                .collect(Collectors.joining(", "));

        String deliveryInfo;
        if (isDeliveryRequired) {
            deliveryInfo = "Доставка на адрес: " + (customer != null ? customer.getAddress() : "Адрес не указан!");
        } else {
            deliveryInfo = "Самовывоз";
        }

        return "Заказ " + orderId + "\n" +
                "  Способ получения: " + deliveryInfo + "\n" +
                "  Пациент: " + (customer != null ? customer.getName() : "Не указан") + "\n" +
                "  Рецепт: " + (prescription != null ? prescription : "Не требуется") + "\n" +
                "  Препараты: " + meds + "\n" +
                "  Статус оплаты: " + (isPrepaid ? "Предоплачен" : "Оплата при получении") + "\n" +
                "  Примечания: " + (notes != null ? notes : "Нет");
    }

    public static class Builder {
        // Обязательные
        private final String orderId;
        private Map<String, Integer> medications = new HashMap<>();

        // Необязательные с значениями по умолчанию
        private boolean isDeliveryRequired = false; // По умолчанию - самовывоз
        private Customer customer;
        private Prescription prescription;
        private boolean isPrepaid = false;
        private String notes;

        public Builder(String orderId) {
            this.orderId = orderId;
        }

        public Builder withCustomer(Customer customer) {
            this.customer = customer;
            return this;
        }

        public Builder withPrescription(Prescription prescription) {
            this.prescription = prescription;
            return this;
        }

        public Builder addMedication(String name, int quantity) {
            this.medications.put(name, quantity);
            return this;
        }

        public Builder requiresDelivery() {
            this.isDeliveryRequired = true;
            return this;
        }

        public Builder prepaid() {
            this.isPrepaid = true;
            return this;
        }

        public Builder withNotes(String notes) {
            this.notes = notes;
            return this;
        }

        public PharmacyOrder build() {
            // Заказ не пустой?
            if (medications.isEmpty()) {
                throw new IllegalStateException("Заказ не может быть пустым.");
            }

            // Если требуется доставка, проверяем, что указан пациент с адресом
            if (isDeliveryRequired && customer == null) {
                throw new IllegalStateException("Для оформления доставки необходимо указать данные пациента с адресом.");
            }

            return new PharmacyOrder(this);
        }
    }
}