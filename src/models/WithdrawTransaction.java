package models;

public class WithdrawTransaction implements Transaction {
    private final String Name = "Withdraw";
    private final int Id;
    private final double Amount;

    public WithdrawTransaction(int id, double amount) {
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
