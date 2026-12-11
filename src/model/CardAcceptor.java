package model;

import java.util.Scanner;

public class CardAcceptor implements MoneyAcceptor {
    private int amount;
    private final Scanner scanner = new Scanner(System.in);

    public CardAcceptor(int amount) {
        this.amount = amount;
    }

    @Override
    public int getAmount() {
        return amount;
    }

    @Override
    public void addMoney() {
        System.out.print("Введите номер карты: ");
        String cardNumber = scanner.nextLine().trim();
        System.out.print("Введите одноразовый пароль: ");
        String otp = scanner.nextLine().trim();

        if (cardNumber.isEmpty() || otp.isEmpty()) {
            System.out.println("Ошибка: данные карты не заполнены");
            return;
        }

        System.out.print("Введите сумму пополнения: ");
        try {
            int value = Integer.parseInt(scanner.nextLine().trim());
            if (value <= 0) {
                System.out.println("Сумма должна быть больше 0");
                return;
            }
            amount += value;
            System.out.println("Баланс пополнен картой на " + value);
        } catch (NumberFormatException e) {
            System.out.println("Некорректная сумма");
        }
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
