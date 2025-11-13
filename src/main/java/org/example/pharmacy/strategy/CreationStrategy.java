package org.example.pharmacy.strategy;

public interface CreationStrategy {
    String creation(String activeComponent, double dosageMg);
}