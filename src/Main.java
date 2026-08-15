import application.BankingSystem;

public class Main {
    public static BankingSystem bankingSystem = new BankingSystem();

    public static void main(String[] args) {
        while(bankingSystem.isRunning) {
            bankingSystem.selectTransaction();
        }
    }
}