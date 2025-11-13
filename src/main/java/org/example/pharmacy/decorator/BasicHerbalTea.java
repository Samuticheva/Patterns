package org.example.pharmacy.decorator;

public class BasicHerbalTea implements Tea {
    @Override
    public double getCost() {
        return 120.0; // Базовая цена травяного чая
    }

    @Override
    public String getDescription() {
        return "Травяной сбор";
    }
}