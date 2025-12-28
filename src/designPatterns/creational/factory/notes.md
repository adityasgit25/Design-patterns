# Factory Pattern

## Purpose
Create objects **without exposing the instantiation logic** to the client.  
The Factory Pattern provides an interface for creating objects, allowing subclasses or implementations to decide which class to instantiate.
Factory creates the object! 

---

## Why Use It?
- Encapsulates object creation logic
- Promotes loose coupling
- Makes code easier to extend and maintain
- Adheres to the **Open/Closed Principle**

---

## Use Cases

### 1. Payment Gateways
Create different payment processors without changing client code.
- Credit Card
- PayPal
- Stripe
- UPI

```java
PaymentGateway gateway = PaymentFactory.create("PAYPAL");
gateway.pay(amount);
