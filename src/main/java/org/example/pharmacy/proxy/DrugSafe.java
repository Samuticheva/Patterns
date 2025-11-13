package org.example.pharmacy.proxy;

public class DrugSafe implements InventoryService {
    @Override
    public void retrieveDrug(String drugName, Staff staff) {
        System.out.println("Сейф открыт. Препарат '" + drugName + "' получен.");
    }
}