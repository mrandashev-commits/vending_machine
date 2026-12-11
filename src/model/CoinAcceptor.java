package model;

public class CoinAcceptor implements MoneyAcceptor {
    private int amount;

    public CoinAcceptor(int amount) {
        this.amount = amount;
    }

    @Override
    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    @Override
    public void addMoney() {
        amount += 10;
        System.out.println("Вы пополнили баланс на 10");
    }

    @Override
    public boolean spend(int price) {
        if (amount < price) {
            return false;
        }
        amount -= price;
        return true;
    }
}
