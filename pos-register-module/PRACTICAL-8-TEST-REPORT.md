# PRACTICAL 8 — TEST REPORT
**Student:** Awoniyi Nasrulahi
**Matric Number:** F/ND/25/3210240
**Group:** 7
**Role:** Testing
**Branch:** practical8-awoniyi

## Topic
Exception Handling, Validation and Access Security

## Tests Performed

1. **Empty product name:** Submitted the Add Product form with the product name empty and checked the validation response.
2. **Zero debt payment:** Attempted to record a payment of zero. The system rejected it with the message: "Enter an amount greater than zero."
3. **Valid debt payment:** Recorded a valid payment of ₦1,000 after the invalid attempt. The payment was accepted.
4. **Exception handling code:** Inspected DebtPaymentDialog.java and confirmed the BusinessException catch handler and error notification.

## Result
The zero-payment validation rejected invalid input, and a valid payment was accepted afterwards. The existing shared BusinessException framework and UI error handling were also inspected.

## Evidence
Five Practical 8 screenshots are being submitted separately as required by the practical guide.
