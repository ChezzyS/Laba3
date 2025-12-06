package Laba3;

import java.util.Scanner;

public class task2_switch {
    static void main(String[] args) {
                Scanner in = new Scanner(System.in);
                System.out.print("Введите название дня недели: ");
                String day = in.nextLine().toLowerCase();
                int number = 0;
                switch (day) {
                    case "понедельник":
                        number = 1;
                        break;
                    case "вторник":
                        number = 2;
                        break;
                    case "среда":
                        number = 3;
                        break;
                    case "четверг":
                        number = 4;
                        break;
                    case "пятница":
                        number = 5;
                        break;
                    case "суббота":
                        number = 6;
                        break;
                    case "воскресенье":
                        number = 7;
                        break;
                    default:
                        System.out.println("Такого дня недели не существует");
                        break;
                }
                if (number != 0) {
                    System.out.println("Номер дня недели: " + number);
                }
            }
        }
