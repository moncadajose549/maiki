import java.util.Scanner;

public class ValidacionContrasena {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final String CONTRASENA_CORRECTA = "sena2025";
        String input;

        do {
            System.out.print("Introduce la contraseña: ");
            input = scanner.nextLine();

            if (!input.equals(CONTRASENA_CORRECTA)) {
                System.out.println("Contraseña incorrecta.");
            }

        } while (!input.equals(CONTRASENA_CORRECTA));

        System.out.println("Acceso permitido.");
        scanner.close();
    }
}
