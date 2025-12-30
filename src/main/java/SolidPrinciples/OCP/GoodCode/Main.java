package SolidPrinciples.OCP.GoodCode;

public class Main {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();

        // Process credit card payment
        CreditCard creditCard = new CreditCard();
        processor.process(creditCard, 100.00);

        // Process PayPal payment
        PayPal payPal = new PayPal();
        processor.process(payPal, 50.00);

        // Process debit card payment
        DebitCard debitCard = new DebitCard();
        processor.process(debitCard, 75.50);

        // Adding a new payment method (e.g., GooglePay) would not require modifying PaymentProcessor
        // We would just create a new class implementing PaymentMethod.
    }

}
