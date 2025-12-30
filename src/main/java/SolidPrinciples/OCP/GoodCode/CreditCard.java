package SolidPrinciples.OCP.GoodCode;

public class CreditCard implements PaymentMethod{
    public void processPayment(double amount) {
        System.out.println("Processing credit card payment of $" + amount);
        // Logic for credit card payment
    }

}
