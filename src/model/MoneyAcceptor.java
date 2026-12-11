package model;

public interface MoneyAcceptor {
    int getAmount();
    void addMoney();
    boolean spend(int price);
}
