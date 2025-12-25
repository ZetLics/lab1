import java.util.Scanner;
import java.util.InputMismatchException;

class Onee {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Введите элементы массива в одну строку: ");
        String input = scanner.nextLine();
        
        String[] parts = input.trim().split("\\s+");
        int N = parts.length;
        
        if (N < 2) {
            System.out.println("Массив должен содержать минимум 2 элемента");
            return;
        }
        
        int[] A = new int[N];
        
        for (int i = 0; i < N; i++) {
            A[i] = parseNumber(parts[i], i+1);
        }
        
        System.out.print("Введите K (0 ≤ K < L < " + N + "): ");
        int K = readIntInRange(scanner, 0, N-3);
        
        System.out.print("Введите L (K < L < " + N + "): ");
        int L = readIntInRange(scanner, K+1, N-1);
        
        reverseSubarray(A, K, L);
        
        System.out.print("Результат: ");
        for (int num : A) {
            System.out.print(num + " ");
        }
    }
    
    private static int parseNumber(String str, int position) {
        while (true) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e) {
                Scanner scanner = new Scanner(System.in);
                System.out.print("Некорректный элемент #" + position + " '" + str + "'. Введите заново: ");
                str = scanner.nextLine();
            }
        }
    }
    
    private static int readIntInRange(Scanner scanner, int min, int max) {
        while (true) {
            try {
                int value = scanner.nextInt();
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.print("Число должно быть в диапазоне [" + min + ", " + max + "]. Повторите: ");
            } catch (InputMismatchException e) {
                System.out.print("Некорректный ввод. Введите целое число: ");
                scanner.next();
            }
        }
    }
    
    private static void reverseSubarray(int[] arr, int K, int L) {
        while (K < L) {
            int temp = arr[K];
            arr[K] = arr[L];
            arr[L] = temp;
            K++;
            L--;
        }
    }
}