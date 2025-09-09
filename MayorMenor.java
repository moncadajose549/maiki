import java.util.Scanner;

public class MayorMenor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int mayor = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Ingresa número " + i + ": ");
            int num = scanner.nextInt();

            if (num > mayor) mayor = num;
            if (num < menor) menor = num;
        }

        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);
        scanner.close();
    }
}
