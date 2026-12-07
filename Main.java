import java.util.Scanner;
class BankAccount {
    double account_number;
    String account_holder;
    double balance;
    BankAccount(double account_number, String account_holder, double balance) {
        this.account_number = account_number;
        this.account_holder = account_holder;
        this.balance = balance;
    }
    void deposit(double deposit_amount) {
        balance = balance + deposit_amount;
        System.out.println("After deposit: " + balance);
    }
    void withdraw(double withdraw_amount) {
        if (withdraw_amount <= balance) {
            balance = balance - withdraw_amount;
            System.out.println("After withdraw: " + balance);
        } else {
            System.out.println("Insufficient balance");
        }
    }
    void display() {
        System.out.println("Account Number: " + account_number);
        System.out.println("Account Holder: " + account_holder);
        System.out.println("Balance: " + balance);
    }
}
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount s = new BankAccount(12345, "Gowri", 5000);
        s.display();
        System.out.println("Enter deposit amount:");
        double d = sc.nextDouble();
        s.deposit(d);
        System.out.println("Enter withdraw amount:");
        double w = sc.nextDouble();
        s.withdraw(w);
        s.display();
    }
}