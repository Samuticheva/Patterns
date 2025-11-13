package org.example.pharmacy.decorator;

public class HoneyDecorator extends TeaDecorator {
    public HoneyDecorator(Tea tea) {
        super(tea);
    }

    @Override
    public double getCost() {
        return super.getCost() + 40.0;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " с мёдом";
    }
}