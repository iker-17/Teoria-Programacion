import java.util.Scanner;

public class Hola {
    public static void main(String[] args) {
        //Leer scanf
        Scanner scanner = new Scanner(System.in);
        System.out.print("Introduce tu nombre: ");
        String nombre = scanner.nextLine();
        System.out.println("Hola, " + nombre);
        scanner.close();
    }
}
  