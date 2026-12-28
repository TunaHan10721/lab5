package exercise2;

/**
 * BankDemo.java
 * Your Name:        İbrahim Tunahan Çakmak
 * Your Student ID:  230446033
 * Your Date:        26.12.2026
 */
public class BankDemo {

    public static void main(String[] args) {

        Bank bank = new Bank();

        bank.arrive("Ali");
        bank.arrive("Ayse");
        bank.arrive("Mehmet");
        bank.arrive("Zeynep");
        bank.arrive("Can");

        bank.displayStatus();

        bank.completeTransaction(2);
        bank.displayStatus();

        bank.completeTransaction(1);
        bank.displayStatus();
    }
}