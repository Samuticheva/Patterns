package org.example.pharmacy.chain;

public class MailItem {
    private final String content;
    private final MailType type;

    public MailItem(String content, MailType type) {
        this.content = content;
        this.type = type;
    }

    public String getContent() {
        return content;
    }

    public MailType getType() {
        return type;
    }
}