package org.example.pharmacy.decorator;

public class BerryDecorator extends TeaDecorator {
    public BerryDecorator(Tea tea) {
        super(tea);
    }

    @Override
    public double getCost() {
        return super.getCost() + 60.0;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " с лесными ягодами";
    }
}