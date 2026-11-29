package ru.job4j.condition;

public class SwitchWeek {
    public static String nameOfDay(int day) {
        String name = "Ошибка";
        switch (day) {
            case 1:
                return "Понедельник";
            case 2:
                return "Вторник";
            case 3:
                return "Среда";
            case 4:
                return "Четверг";
            case 5:
                return "Пятница";
            case 6:
                return "Суббота";
            case 7:
                return "Воскресенье";
            default:
                return name;
        }
    }

    public static void main(String[] args) {
        String result = nameOfDay(1);
        System.out.println(result);
        result = nameOfDay(3);
        System.out.println(result);
        result = nameOfDay(6);
        System.out.println(result);
    }
}
