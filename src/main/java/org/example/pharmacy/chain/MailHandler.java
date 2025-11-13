package org.example.pharmacy.chain;

public abstract class MailHandler {
    protected MailHandler nextHandler;

    public MailHandler setNext(MailHandler next) {
        this.nextHandler = next;
        return next;
    }

    public abstract void processMail(MailItem mail);
}