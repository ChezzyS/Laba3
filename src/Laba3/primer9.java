package Laba3;
import java.util.Random;

public class primer9 {
    static void main(String[] args) {
        int n = 10;  // размер массива
        int[] array = new int[n];
        Random rnd = new Random();

        // Заполняем массив случайными числами от 0 до 99
        for (int i = 0; i < n; i++) {
            array[i] = rnd.nextInt(100);
        }

        // Выводим массив в консоль
        System.out.println("Исходный массив:");
        for (int i = 0; i < n; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();

        // Находим минимальный элемент
        int minValue = array[0];
        for (int i = 1; i < n; i++) {
            if (array[i] < minValue) {
                minValue = array[i];
            }
        }

        // Выводим результат
        System.out.println("Минимальное значение: " + minValue);
        System.out.print("Индексы элементов с минимальным значением: ");

        // Находим и выводим все индексы минимального элемента
        for (int i = 0; i < n; i++) {
            if (array[i] == minValue) {
                System.out.print(i + " ");
            }
        }
    }
}

