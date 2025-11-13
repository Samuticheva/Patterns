package org.example.pharmacy.decorator;

public class MilkDecorator extends TeaDecorator {
    public MilkDecorator(Tea tea) {
        super(tea);
    }

    @Override
    public double getCost() {
        return super.getCost() + 30.0; // Стоимость обёрнутого чая + стоимость молока
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " с молоком"; // Описание обёрнутого чая + описание добавки
    }
}