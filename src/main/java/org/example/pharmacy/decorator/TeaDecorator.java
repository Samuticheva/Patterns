package org.example.pharmacy.decorator;

public abstract class TeaDecorator implements Tea {
    protected final Tea decoratedTea;

    public TeaDecorator(Tea tea) {
        this.decoratedTea = tea;
    }

    @Override // Конкретные декораторы переопределяют это поведение
    public double getCost() {
        return decoratedTea.getCost();
    }

    @Override
    public String getDescription() {
        return decoratedTea.getDescription();
    }
}