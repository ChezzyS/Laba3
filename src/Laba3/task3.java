package Laba3;

import java.util.Scanner;

public class task3 {
    static void main(String[] args) {
                Scanner in = new Scanner(System.in);
                System.out.print("Введите количество чисел в последовательности: ");
                int count = in.nextInt();
                if (count <= 0) {
                    System.out.println("Количество должно быть положительным числом");
                    return;
                }
                int prev = 1;
                int current = 1;
                int next;
                int i = 2;
                System.out.print("Последовательность Фибоначчи: " + prev);
                if (count > 1) {
                    System.out.print(" " + current);
                }
                while (i < count) {
                    next = prev + current;
                    System.out.print(" " + next);
                    prev = current;
                    current = next;
                    i++;
                }
            }
        }




