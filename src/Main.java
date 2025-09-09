import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        start();
    }

    static void start() {
        System.out.println("Введите Вашу сумма:" );
        Scanner sc = new Scanner(System.in);
        int valueSum = sc.nextInt();

        System.out.println("Выберите нужную валюту: ");
        System.out.println("1. USD");
        System.out.println("2. EUR");
        int choiceType = sc.nextByte();

        String result = convertCurrency(valueSum, choiceType);
        int dotIndex = result.indexOf(".");
        String finalResult = result.substring(0, dotIndex + 2);
        System.out.println("По текущему курсу сумма составит: " + finalResult);
        start();
    }

    static String convertCurrency(int valueSum, int choiceType) {
        double rubToUsd = 0.012;
        double rubToEuro = 0.011;
        switch (choiceType) {
            case 1:
                double usdResult = valueSum *rubToUsd;
                return String.valueOf(usdResult);
            case 2:
                double euroResult = valueSum *rubToEuro;
                return String.valueOf(euroResult);
        }
        return "0";
    }
}
