package designPatterns.creational.factory;

public interface Payment {
    void pay();
}

class UpiPayment implements Payment {
    public void pay() {
        System.out.println("Paying via UPI");
    }
}

class CardPayment implements Payment {
    public void pay() {
        System.out.println("Paying via Card");
    }
}