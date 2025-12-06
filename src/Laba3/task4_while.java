package Laba3;

import java.util.Scanner;

public class task4_while {
    static void main(String[] args) {

                Scanner in = new Scanner(System.in);

                System.out.print("Введите первое число: ");
                int num1 = in.nextInt();

                System.out.print("Введите второе число: ");
                int num2 = in.nextInt();

                // Определяем начальное и конечное значение
                int start = Math.min(num1, num2);
                int end = Math.max(num1, num2);

                System.out.println("Числа от " + start + " до " + end + ":");

                while (start <= end) {
                    System.out.print(start + " ");
                    start++;
                }
            }
        }
