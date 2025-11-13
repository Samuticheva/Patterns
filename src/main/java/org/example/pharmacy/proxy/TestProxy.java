package org.example.pharmacy.proxy;

public class TestProxy {
    public static void main(String[] args) {
        InventoryService realSafe = new DrugSafe();

        InventoryService safeProxy = new SecureDrugSafeProxy(realSafe);

        Staff seniorStaff = new Staff("Анна Викторовна", true);
        Staff juniorStaff = new Staff("Иван Смирнов", false);

        System.out.println("Попытка доступа от провизора!");
        safeProxy.retrieveDrug("Фентанил", seniorStaff);

        System.out.println("\nПопытка доступа от фармацевта!");
        safeProxy.retrieveDrug("Оксикодон", juniorStaff);
    }
}