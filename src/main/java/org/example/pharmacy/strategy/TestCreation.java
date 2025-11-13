package org.example.pharmacy.strategy;

public class TestCreation {
    public static void main (String[] args) {
        CreationStrategy tabletStrategy = new TabletPressStrategy();
        CreationStrategy capsuleStrategy = new CapsuleFillingStrategy();
        CreationStrategy powderStrategy = new PowderMixingStrategy();

        CreationMachine machine = new CreationMachine(tabletStrategy);

        System.out.println("Машина создаёт таблетки!");
        machine.manufactureDose("Ибупрофен", 400.0);
        machine.manufactureDose("Магний", 200.0);

        machine.setStrategy(capsuleStrategy);
        System.out.println("\nМашина создаёт капсулы!");
        machine.manufactureDose("Омега 3", 1000.0);

        machine.setStrategy(powderStrategy);
        System.out.println("\nМашина создаёт порошки!");
        machine.manufactureDose("Нимесулид", 100.0);
    }
}