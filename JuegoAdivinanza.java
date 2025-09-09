import java.util.Scanner;
import java.util.Random;

public class JuegoAdivinanza {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();
        int secreto = rand.nextInt(50) + 1;
        int intento;

        do {
            System.out.print("Adivina el número (entre 1 y 50): ");
            intento = scanner.nextInt();

            if (intento < secreto) {
                System.out.println("Demasiado bajo.");
            } else if (intento > secreto) {
                System.out.println("Demasiado alto.");
            } else {
                System.out.println("¡Correcto! El número era " + secreto);
            }

        } while (intento != secreto);
        scanner.close();
    }
}
