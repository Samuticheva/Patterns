package org.example.pharmacy.strategy;

public class CapsuleFillingStrategy implements CreationStrategy{
    @Override
    public String creation(String activeComponent, double dosageMg) {
        System.out.println("Процесс: наполнение желатиновой оболочки порошком активного вещества.");
        return "Готовый препарат: Капсула '" + activeComponent + "' (" + dosageMg + " мг).";
    }
}