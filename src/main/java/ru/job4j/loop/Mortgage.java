package ru.job4j.loop;

public class Mortgage {
    public static int year(double amount, double salary, double precent) {
        int year = 0;
        while (amount > 0) {
            amount = (amount + (amount * (precent / 100))) - salary;
            year++;
        }
        return year;
    }
}
