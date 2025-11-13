package org.example.pharmacy.adapter;

public class PharmacySystem {
    public void checkAvailability(UnifiedDrugRegistry registry, String drugName) {
        System.out.println("ФармСистема: проверяю наличие '" + drugName + "' через единый реестр...");

        if (registry.isDrugAvailable(drugName)) {
            System.out.println("ФармСистема: результат – '" + drugName + "' в наличии.");
        } else {
            System.out.println("ФармСистема: результат – '" + drugName + "' отсутствует.");
        }
    }
}