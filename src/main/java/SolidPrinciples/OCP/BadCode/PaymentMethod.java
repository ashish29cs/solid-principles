package SolidPrinciples.OCP.BadCode;

public class PaymentMethod {
    public void processPayment(double amount, String type) {
        if (type.equals("credit_card")) {
            System.out.println("Processing credit card payment of $" + amount);
            // Logic for credit card payment
        } else if (type.equals("paypal")) {
            System.out.println("Processing PayPal payment of $" + amount);
            // Logic for PayPal payment
        } else if (type.equals("bank_transfer")) {
            System.out.println("Processing bank transfer payment of $" + amount);
            // Logic for bank transfer payment
        }
        // This violates OCP because adding a new payment method requires modifying this class.
    }

}
