package com.inventory.fulfillment.service;

/** Thrown when stock input is invalid. Says which field is wrong so the UI/API can point at it. */
public class InvalidStockException extends IllegalArgumentException {

    private final String field;

    public InvalidStockException(String field, String message) {
        super(message);
        this.field = field;
    }

    public String getField() {
        return field;
    }
}
