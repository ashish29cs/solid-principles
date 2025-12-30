package SolidPrinciples.OCP.GoodCode;

public class DebitCard implements  PaymentMethod{
    public void processPayment(double amount) {
        System.out.println("Processing debit card payment of $" + amount);
        // Logic for debit card payment
    }

}
