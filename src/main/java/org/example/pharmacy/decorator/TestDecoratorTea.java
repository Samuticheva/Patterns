package org.example.pharmacy.decorator;

public class TestDecoratorTea {
    public static void main(String[] args) {
        Tea simpleTea = new BasicHerbalTea(); // Просто травяной чай
        printOrder(simpleTea);

        Tea teaWithMilk = new MilkDecorator(new BasicHerbalTea()); // Чай с молоком
        printOrder(teaWithMilk);

        Tea complexTea = new BasicHerbalTea();
        complexTea = new BerryDecorator(complexTea); // Оборачиваем в декоратор ягод
        complexTea = new HoneyDecorator(complexTea); // Результат оборачиваем в декоратор мёда
        printOrder(complexTea);

        Tea allInclusiveTea = new HoneyDecorator(new MilkDecorator(new BerryDecorator(new BasicHerbalTea()))); // Комбо
        printOrder(allInclusiveTea);
    }

    private static void printOrder(Tea tea) {
        System.out.println("Ваш заказ: " + tea.getDescription());
        System.out.printf("Итоговая стоимость: %.2f руб.\n", tea.getCost());
    }
}