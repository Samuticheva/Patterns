package org.example.pharmacy.chain;

public class FeedbackHandler extends MailHandler {
    @Override
    public void processMail(MailItem mail) {
        if (mail.getType() == MailType.FEEDBACK) {
            System.out.println("Заведующая аптекой: получен отзыв от клиента. Принимаю к сведению.");
            System.out.println("Содержание отзыва: " + mail.getContent());
        } else {
            System.out.println("Заведующая аптекой: получено письмо неопределенного типа. Перемещаю в папку 'Прочее'.");
            System.out.println("Содержание: " + mail.getContent());
        }
    }
}