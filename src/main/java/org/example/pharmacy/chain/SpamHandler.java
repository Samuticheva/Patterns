package org.example.pharmacy.chain;

public class SpamHandler extends MailHandler {
    @Override
    public void processMail(MailItem mail) {
        if (mail.getType() == MailType.SPAM) {
            System.out.println("Спам-фильтр: письмо помечено как спам и удалено! [" + mail.getContent() + "]"); // Письмо дальше не передаётся
        } else if (nextHandler != null) {
            System.out.println("Спам-фильтр: письмо не спам, тогда передаю дальше...");
            nextHandler.processMail(mail);
        }
    }
}