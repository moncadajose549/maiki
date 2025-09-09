import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("ingrese su edad");
        Integer edad = scanner.nextInt();

        if(edad <= 12){
            System.out.println("eres un niño");
        }else if (edad >= 13 && edad <= 17){
            System.out.println("eres un adolecente");
        }else if (edad >= 18 && edad <= 59){
            System.out.println("eres un adulto");
        }else{
            System.out.println("eres un adulto mayor");
        }

        scanner.close();
        
    }
    
}
