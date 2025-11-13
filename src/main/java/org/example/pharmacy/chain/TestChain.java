package org.example.pharmacy.chain;

public class TestChain {
    public static void main(String[] args) { // Создала обработчиков
        MailHandler spamHandler = new SpamHandler();
        MailHandler orderHandler = new OrderHandler();
        MailHandler feedbackHandler = new FeedbackHandler();

        spamHandler.setNext(orderHandler).setNext(feedbackHandler); // Цепочка такая: сначала отсеиваем спам, потом заказы, затем отзывы

        // Письма для теста
        MailItem mailOrder = new MailItem("Заказ: омега 3 капсулы - 1 уп., Магний таблетки - 2 уп.", MailType.ORDER);
        MailItem mailFeedback = new MailItem("Спасибо за быструю доставку и вежливое обслуживание!", MailType.FEEDBACK);
        MailItem mailSpam = new MailItem("Увеличьте свой доход за 3 дня!", MailType.SPAM);
        MailItem mailOther = new MailItem("Здравствуйте, Вы работаете в субботу?", MailType.OTHER);

        System.out.println("Обработка письма с заказом!");
        spamHandler.processMail(mailOrder);

        System.out.println("\nОбработка письма с отзывом!");
        spamHandler.processMail(mailFeedback);

        System.out.println("\nОбработка спам-письма!");
        spamHandler.processMail(mailSpam);

        System.out.println("\nОбработка письма, которое не вписалось ни в одну из категорий!");
        spamHandler.processMail(mailOther);
    }
}