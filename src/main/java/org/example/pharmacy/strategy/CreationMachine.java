package org.example.pharmacy.strategy;

public class CreationMachine {
    private CreationStrategy strategy;

    public CreationMachine(CreationStrategy initialStrategy) {
        this.strategy = initialStrategy;
    }

    public void setStrategy(CreationStrategy strategy) {
        this.strategy = strategy;
    }

    public void manufactureDose(String activeComponent, double dosageMg) {

        String finalMedicine = strategy.creation(activeComponent, dosageMg);

        System.out.println(finalMedicine);

    }
}