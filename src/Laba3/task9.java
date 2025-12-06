package Laba3;

import java.util.Random;

public class task9 {
        public static void main(String[] args) {
            // Параметры массива
            final int SIZE = 10;  // размер массива
            final int MIN_VALUE = -50;  // минимальное значение случайного числа
            final int MAX_VALUE = 50;   // максимальное значение случайного числа
            // Создаем и заполняем массив случайными числами
            int[] array = new int[SIZE];
            Random rnd = new Random();

            // Заполняем массив
            for (int i = 0; i < SIZE; i++) {
                array[i] = rnd.nextInt(MAX_VALUE - MIN_VALUE + 1) + MIN_VALUE;
            }
            // Выводим исходный массив
            System.out.println("Исходный массив:");
            for (int i = 0; i < SIZE; i++) {
                System.out.print(array[i] + " ");
            }
            System.out.println();
            // Находим минимальный элемент
            int minValue = array[0];
            for (int i = 1; i < SIZE; i++) {
                if (array[i] < minValue) {
                    minValue = array[i];
                }
            }
            // Выводим результат
            System.out.println("\nМинимальное значение: " + minValue);
            System.out.print("Индексы элементов с минимальным значением: ");
            // Находим и выводим все индексы минимального элемента
            for (int i = 0; i < SIZE; i++) {
                if (array[i] == minValue) {
                    System.out.print(i + " ");
                }
            }
        }
}