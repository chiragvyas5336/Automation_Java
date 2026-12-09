// Write a Java program that creates an interface Payment with a method pay(), and a class UPI that implements the Payment interface. Create a UPI object and call the pay() method.

public class ImplementanInterfaceinJava {
    public static void main(String[] args) {
        UPI upi = new UPI();
        upi.pay();
    }
}

interface Payment {
    void pay();
}

class UPI implements Payment {
    @Override
    public void pay() {
        System.out.println("Payment completed via UPI.");
    }
}
