package Laba3;

import java.util.Scanner;

public class task6 {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int[] array = null;
            int size = 0;
            // Обработка ввода размера массива
            while (true) {
                try {
                    System.out.print("Введите размер массива (положительное число): ");
                    size = in.nextInt();

                    if (size <= 0) {
                        throw new IllegalArgumentException("Размер должен быть положительным числом");
                    }
                    array = new int[size];
                    break;
                } catch (Exception e) {
                    System.out.println("Ошибка ввода! " + e.getMessage());
                    System.out.println("Попробуйте ввести размер массива еще раз.");
                }
            }
            // Заполнение массива числами, дающими остаток 2 при делении на 5
            int number = 2;  // Первое число, удовлетворяющее условию
            for (int i = 0; i < size; i++) {
                array[i] = number;
                number += 5;  // Следующее число будет на 5 больше
            }
            // Вывод результата
            System.out.println("\nСозданный массив:");
            for (int i = 0; i < array.length; i++) {
                System.out.print(array[i] + " ");
            }
        }
    }


