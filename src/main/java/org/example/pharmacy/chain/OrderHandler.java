package org.example.pharmacy.chain;

public class OrderHandler extends MailHandler {
    @Override
    public void processMail(MailItem mail) {
        if (mail.getType() == MailType.ORDER) {
            System.out.println("Фармацевт: получен новый заказ, начинаю собирать.");
            System.out.println("Содержание заказа: " + mail.getContent()); // Обработка завершается
        } else if (nextHandler != null) {
            System.out.println("Фармацевт: это не заказ, тогда передаю дальше...");
            nextHandler.processMail(mail);
        }
    }
}