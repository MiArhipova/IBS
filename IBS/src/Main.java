import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Запрашиваем у пользователя число N
        int N;
        while (true) {
            System.out.print("Введите число N (N >= 3): ");
            N = scanner.nextInt();
            if (N >= 3) {
                break;
            } else {
                System.out.println("Пожалуйста, введите число больше или равное 3.");
            }
        }

        // Создаем двумерный массив NxN и заполняем его случайными числами
        int[][] array = new int[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                array[i][j] = random.nextInt(100) + 1; // Случайные числа от 1 до 100
            }
        }

        // Выводим массив на экран
        System.out.println("Сгенерированный массив:");
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(array[i][j] + "\t");
            }
            System.out.println();
        }

        // Находим минимальный элемент побочной диагонали
        int minValue = Integer.MAX_VALUE;
        for (int i = 0; i < N; i++) {
            int value = array[i][N - 1 - i]; // Элементы побочной диагонали
            if (value < minValue) {
                minValue = value;
            }
        }

        // Выводим минимальный элемент побочной диагонали
        System.out.println("Минимальный элемент побочной диагонали: " + minValue);

        scanner.close();
    }
}