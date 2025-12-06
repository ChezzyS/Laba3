package Laba3;

public class task7 {
        public static void main(String[] args) {
            // Определяем размер массива
            final int SIZE = 10;
            // Создаем символьный массив
            char[] charArray = new char[SIZE];
            // Заполняем массив буквами через одну
            char currentChar = 'a';  // Начальная буква
            for (int i = 0; i < SIZE; i++) {
                charArray[i] = currentChar;
                currentChar += 2;  // Переходим к следующей букве через одну
            }
            // Выводим массив в прямом порядке
            System.out.println("Массив в прямом порядке:");
            for (char ch : charArray) {
                System.out.print(ch + " ");
            }
            System.out.println();
            // Выводим массив в обратном порядке
            System.out.println("Массив в обратном порядке:");
            for (int i = SIZE - 1; i >= 0; i--) {
                System.out.print(charArray[i] + " ");
            }
        }
    }


