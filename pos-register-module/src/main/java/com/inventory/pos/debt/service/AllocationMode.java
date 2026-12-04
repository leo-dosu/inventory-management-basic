package com.inventory.pos.debt.service;

/** How a debt payment is shared across a customer's unpaid invoices. */
public enum AllocationMode {

    /** Spread the payment over all unpaid invoices, oldest due date first. */
    OLDEST_FIRST,

    /** Put the whole payment on one named invoice and leave the others untouched. */
    SPECIFIC_INVOICE
}
