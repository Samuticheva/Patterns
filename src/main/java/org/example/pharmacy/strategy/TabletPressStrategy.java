package org.example.pharmacy.strategy;

public class TabletPressStrategy implements CreationStrategy {
    @Override
    public String creation(String activeComponent, double dosageMg) {
        System.out.println("Процесс: прессование активного вещества со вспомогательными веществами.");
        return "Готовый препарат: Таблетка '" + activeComponent + "' (" + dosageMg + " мг).";
    }
}