package org.example.pharmacy.proxy;

public class SecureDrugSafeProxy implements InventoryService {
    private final InventoryService realSafe; // Ссылка на интерфейс

    public SecureDrugSafeProxy(InventoryService realSafe) { // Зависимость через конструктор
        this.realSafe = realSafe;
    }

    @Override
    public void retrieveDrug(String drugName, Staff staff) {
        System.out.println("Прокси: попытка доступа к сейфу от " + staff.getName());
        if (staff.hasHighLevelAccess()) {
            System.out.println("Прокси: доступ разрешён.");
            logAccess(staff, drugName);
            realSafe.retrieveDrug(drugName, staff);
        } else {
            System.out.println("Прокси: доступ запрещён. " + staff.getName() + " не имеет права доступа.");
        }
    }

    private void logAccess(Staff staff, String drugName) {
        System.out.println("Запись: " + staff.getName() + " может взять препарат '" + drugName + "' в " + new java.util.Date());
    }
}