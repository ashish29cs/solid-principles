package SolidPrinciples.OCP.GoodCode;

public class PaymentProcessor {
    public void process(PaymentMethod paymentMethod, double amount) {
        paymentMethod.processPayment(amount);
    }

}
