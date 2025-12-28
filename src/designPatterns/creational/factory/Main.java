package designPatterns.creational.factory;

public class Main {
    public static void main(String[] args) {
        Payment payment = PaymentFactory.getPayment("UPI");
        payment.pay();
    }
}
