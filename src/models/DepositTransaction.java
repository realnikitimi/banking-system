package models;

public class DepositTransaction implements Transaction {
    private final String Name = "Deposit";
    private final int Id;
    private final double Amount;

    public DepositTransaction(int id, double amount) {
        Amount = amount;
        Id = id;
    }

    @Override
    public String getTransactionName() {
        return Name;
    }

    @Override
    public double getAmount() {
        return Amount;
    }
}
