import java.util.Scanner;

public class Suma {
    public static void main(String[] args) {
        float a, b, c = 0.0f;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce el primer número: ");
        a = scanner.nextFloat();
        System.out.println("Introduce el segundo número: ");
        b = scanner.nextFloat();
        c = a + b;
        System.out.println("La suma de " + a + " y " + b + " es: " + c);
        scanner.close();
    }
}
