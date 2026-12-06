package ru.job4j.array;

public class ArrayDefinition {
    public static void main(String[] args) {
        short[] ages = new short[10];
        String[] surnames = new String[100500];
        float[] prices = new float[40];
        System.out.println(ages.length);
        System.out.println(surnames.length);
        System.out.println(prices.length);
        String[] name = new String[4];
        name[0] = "artem";
        name[1] = "nurlan";
        name[2] = "ura";
        name[3] = "vlad";
        for (int i = 0; i < name.length; i++) {
            System.out.println(name[i]);
        }
    }
}
