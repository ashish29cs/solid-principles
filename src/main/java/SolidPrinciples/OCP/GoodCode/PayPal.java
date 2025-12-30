package SolidPrinciples.OCP.GoodCode;

public class PayPal implements PaymentMethod{
    public void processPayment(double amount) {
        System.out.println("Processing PayPal payment of $" + amount);
        // Logic for PayPal payment
    }

}
