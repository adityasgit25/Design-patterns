package designPatterns.creational.factory;

public class PaymentFactory {
    public static Payment getPayment(String type) {
        return switch (type) {
            case "UPI" -> new UpiPayment();
            case "CARD" -> new CardPayment();
            default -> throw new IllegalArgumentException("Invalid payment type");
        };
    }
}

