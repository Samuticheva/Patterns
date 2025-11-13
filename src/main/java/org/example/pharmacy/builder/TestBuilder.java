package org.example.pharmacy.builder;

public class TestBuilder {
    public static void main(String[] args) {
        Customer customer = new Customer("Кот Шлёпа", "ул. Доброты, д. 5, кв. 55");
        Prescription prescription = new Prescription("8080", "Большой Кот");

        System.out.println("Заказ на доставку!");
        PharmacyOrder deliveryOrder = new PharmacyOrder.Builder("ORD-101")
                .withCustomer(customer)
                .addMedication("Валериана таблетки", 1)
                .requiresDelivery()
                .build();
        System.out.println(deliveryOrder);

        System.out.println("Заказ на самовывоз!");
        PharmacyOrder pickupOrder = new PharmacyOrder.Builder("ORD-102")
                .addMedication("Метопролол", 3) // По умолчанию будет самовывоз
                .build();
        System.out.println(pickupOrder);

        System.out.println("Использование силы Директора!");
        OrderDirector director = new OrderDirector();

        PharmacyOrder.Builder deliveryBuilder = new PharmacyOrder.Builder("ORD-103");
        director.constructPrescriptionDeliveryOrder(deliveryBuilder, customer, prescription, "Лизиноприл");
        System.out.println(deliveryBuilder.build());

        System.out.println("Пример с ошибкой валидации!");
        try {
            new PharmacyOrder.Builder("ORD-104")
                    .addMedication("Парацетамол", 1)
                    .requiresDelivery() // Хотим доставку, но адреса нэт
                    .build();
        } catch (IllegalStateException e) {
            System.out.println("Ошибка при сборке заказа: " + e.getMessage());
        }
    }
}