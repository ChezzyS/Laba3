package timus;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class task_1034 {

        static int N;
        static int[][] queens; // координаты ферзей [X][Y]
        static Set<String> peacefulPositions; // для хранения уникальных позиций
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            N = in.nextInt();
            queens = new int[N][2];
            // Считываем координаты ферзей
            for (int i = 0; i < N; i++) {
                queens[i][0] = in.nextInt(); // X
                queens[i][1] = in.nextInt(); // Y
            }
            in.close();
            peacefulPositions = new HashSet<>();
            // Добавляем исходную позицию (если она мирная)
            if (isPeaceful(queens)) {
                peacefulPositions.add(getPositionHash(queens));
            }
            // Генерируем все перестановки трёх ферзей
            permuteThreeQueens(0, new boolean[N], new int[3]);
            System.out.println(peacefulPositions.size() - 1); // вычитаем исходную позицию
        }
        // Проверка, что позиция мирная (ферзи не бьют друг друга)
        static boolean isPeaceful(int[][] q) {
            for (int i = 0; i < N; i++) {
                for (int j = i + 1; j < N; j++) {
                    if (q[i][0] == q[j][0] || // по вертикали
                            q[i][1] == q[j][1] || // по горизонтали
                            Math.abs(q[i][0] - q[j][0]) == Math.abs(q[i][1] - q[j][1])) { // по диагонали
                        return false;
                    }
                }
            }
            return true;
        }
        // Генерация всех перестановок трёх ферзей
        static void permuteThreeQueens(int count, boolean[] used, int[] selected) {
            if (count == 3) {
                int[][] newQueens = queens.clone();
                // Переставляем выбранных трёх ферзей
                for (int i = 0; i < 3; i++) {
                    for (int j = i + 1; j < 3; j++) {
                        swap(newQueens, selected[i], selected[j]);
                    }
                }
                // Проверяем, мирная ли новая позиция
                if (isPeaceful(newQueens)) {
                    peacefulPositions.add(getPositionHash(newQueens));
                }
                return;
            }
            for (int i = 0; i < N; i++) {
                if (!used[i]) {
                    used[i] = true;
                    selected[count] = i;
                    permuteThreeQueens(count + 1, used, selected);
                    used[i] = false;
                }
            }
        }
        // Обмен ферзей i и j
        static void swap(int[][] q, int i, int j) {
            int[] temp = q[i];
            q[i] = q[j];
            q[j] = temp;
        }
        // Хэш-строка для уникальной идентификации позиции
        static String getPositionHash(int[][] q) {
            Arrays.sort(q, (a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]);
            StringBuilder sb = new StringBuilder();
            for (int[] coord : q) {
                sb.append(coord[0]).append(coord[1]).append(",");
            }
            return sb.toString();
        }
    }


