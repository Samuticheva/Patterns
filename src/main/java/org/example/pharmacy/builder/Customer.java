package org.example.pharmacy.builder;

public class Customer {
    private final String name;
    private final String address;
    public Customer(String name, String address) {
        if (address == null || address.trim().isEmpty()) { // Проверка, что адрес не пустой
            throw new IllegalArgumentException("Адрес покупателя не может быть пустым.");
        }
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    @Override
    public String toString() {
        return name + ", адрес: " + address;
    }
}