package org.example.pharmacy.builder;

public class OrderDirector {
    public void constructPrescriptionDeliveryOrder(PharmacyOrder.Builder builder, Customer customer, Prescription prescription, String drugName) {
        builder.withCustomer(customer)
                .withPrescription(prescription)
                .addMedication(drugName, 1)
                .requiresDelivery(); // Доставка
    }

    public void constructOtcPickupOrder(PharmacyOrder.Builder builder, String drugName, int quantity) {
        builder.addMedication(drugName, quantity);
    }
}