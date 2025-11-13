package org.example.pharmacy.strategy;

public class PowderMixingStrategy implements CreationStrategy{
    @Override
    public String creation(String activeComponent, double dosageMg) {
        System.out.println("Процесс: смешивание активного вещества со вспомогательными веществами.");
        return "Готовый препарат: Порошок для приготовления раствора '" + activeComponent + "' (" + dosageMg + " мг) в саше.";
    }
}