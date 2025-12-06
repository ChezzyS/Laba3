package timus;

import java.util.Scanner;

public class task_1014 {

        public static void main(String[] args) {
            System.out.println("Введите число:");
            Scanner in = new Scanner(System.in);
            long N = in.nextLong();
            in.close();
            if (N == 0) {
                System.out.println(10); // Минимальное число с произведением цифр 0 — это 10
                return;
            }
            if (N == 1) {
                System.out.println(1); // Произведение цифр числа 1 равно 1
                return;
            }
            StringBuilder result = new StringBuilder();
            // Делим N на цифры от 9 до 2, чтобы получить минимальное число
            for (int digit = 9; digit >= 2; digit--) {
                while (N % digit == 0) {
                    result.append(digit);
                    N /= digit;
                }
            }
            // Если после всех делений N не равно 1, значит, такого числа не существует
            if (N != 1) {
                System.out.println(-1);
                return;
            }
            // Переворачиваем строку, чтобы получить минимальное число
            String minNumber = result.reverse().toString();
            System.out.println(minNumber);
        }
    }

