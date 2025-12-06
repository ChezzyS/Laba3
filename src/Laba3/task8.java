package Laba3;

public class task8 {

        public static void main(String[] args) {
            // Определяем размер массива
            final int SIZE = 10;
            // Создаем символьный массив
            char[] consonants = new char[SIZE];
            // Начальная буква
            char currentChar = 'B';  // Начинаем с 'B', так как 'A' - гласная
            int index = 0;
            // Заполняем массив согласными буквами
            while (index < SIZE) {
                // Проверяем, является ли буква гласной
                if (currentChar != 'A' && currentChar != 'E' && currentChar != 'I' &&
                        currentChar != 'O' && currentChar != 'U') {
                    consonants[index] = currentChar;
                    index++;
                }
                currentChar++;  // Переходим к следующей букве
            }
            // Выводим массив
            System.out.println("Массив согласных букв:");
            for (char ch : consonants) {
                System.out.print(ch + " ");
            }
        }
    }

