package org.example.pharmacy.proxy;

public class Staff {
    private String name;
    private boolean hasHighLevelAccess;

    public Staff(String name, boolean hasAccess) {
        this.name = name;
        this.hasHighLevelAccess = hasAccess;
    }
    public String getName() {
        return name;
    }
    public boolean hasHighLevelAccess() {
        return hasHighLevelAccess;
    }
}