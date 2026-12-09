// Write a Java program that creates a class BankAccount with a private balance field, initializes it through a constructor, provides a deposit method to add money, and a getter to check the balance. Demonstrate the functionality in the main method.

public class CreateaBankAccountClassUsingEncapsulation {
    static class BankAccount {
        private double balance;

        public BankAccount(double initialBalance) {
            this.balance = initialBalance >= 0 ? initialBalance : 0.0;
        }

        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
                System.out.println("Deposited: " + amount);
            } else {
                System.out.println("Invalid deposit amount: " + amount);
            }
        }

        public double getBalance() {
            return balance;
        }
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000.0);
        System.out.println("Initial balance: " + account.getBalance());

        account.deposit(500.0);
        System.out.println("Updated balance: " + account.getBalance());
    }
}
