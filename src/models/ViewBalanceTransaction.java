package models;

public class ViewBalanceTransaction implements Transaction {
    private final String Name = "View Balance";
    private final int Id;

    public ViewBalanceTransaction(int id)  {
        Id = id;
    }

    @Override
    public String getTransactionName() {
        return Name;
    }

    @Override
    public double getAmount() {
        return 0;
    }
}
