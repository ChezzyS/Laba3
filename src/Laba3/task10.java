package Laba3;

import java.util.Arrays;
import java.util.Random;

public class task10 {
          public static void main(String[] args) {
            // Параметры массива
            final int SIZE = 10;  // размер массива
            final int MIN_VALUE = 1;  // минимальное значение случайного числа
            final int MAX_VALUE = 100;  // максимальное значение случайного числа
            // Создаем и заполняем массив случайными числами
            int[] array = new int[SIZE];
            Random rnd = new Random();
            // Заполняем массив
            for (int i = 0; i < SIZE; i++) {
                array[i] = rnd.nextInt(MAX_VALUE - MIN_VALUE + 1) + MIN_VALUE;
            }
            // Выводим исходный массив
            System.out.println("Исходный массив:");
            System.out.println(Arrays.toString(array));
            // Сортируем массив в порядке убывания
            Arrays.sort(array);  // сначала сортируем по возрастанию
            reverseArray(array);  // затем переворачиваем массив
            // Выводим отсортированный массив
            System.out.println("\nМассив после сортировки (по убыванию):");
            System.out.println(Arrays.toString(array));
        }
        // Метод для переворота массива
        private static void reverseArray(int[] array) {
            int left = 0;
            int right = array.length - 1;
            while (left < right) {
                // Меняем элементы местами
                int temp = array[left];
                array[left] = array[right];
                array[right] = temp;
                left++;
                right--;
            }
        }
    }


