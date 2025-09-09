import java.util.Scanner;

public class SerieFibonacci {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("¿Cuántos números de Fibonacci quieres ver?: ");
        int n = scanner.nextInt();

        int a = 0, b = 1;
        System.out.print("Serie Fibonacci: ");

        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int temp = a + b;
            a = b;
            b = temp;
        }
        scanner.close();
    }
}
