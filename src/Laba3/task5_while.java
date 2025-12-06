package Laba3;

import java.util.Scanner;

public class task5_while {



        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);

            System.out.print("Введите количество чисел для суммирования: ");
            int count = in.nextInt();

            if (count <= 0) {
                System.out.println("Количество должно быть положительным числом");
                return;
            }

            int number = 0;
            int sum = 0;
            int found = 0;

            System.out.print("Числа, удовлетворяющие условию: ");

            while (found < count) {
                if (number % 5 == 2 || number % 3 == 1) {
                    System.out.print(number + " ");
                    sum += number;
                    found++;
                }
                number++;
            }

            System.out.println("\nСумма чисел: " + sum);
        }
    }


