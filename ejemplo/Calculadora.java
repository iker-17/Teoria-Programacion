import java.util.Scanner;
//Calculadora para seguir ejecutando usando switch y case, y tambien un while infinito o algo repetir la calculadora pero una opcion ( 1 volver 0 salir)para ver si salir o volver a ejecutar para seguir ejecutando hasta que el usuario quiera salir. Se debe usar un booleano para salir del while.
public class Calculadora {
    public static void main(String[] args) {
        float a, b, c = 0.0f;
        int opcion=0;
        boolean salir = false;
        Scanner scanner = new Scanner(System.in);
        while (!salir) {
            System.out.println("Ingrese la operación a realizar (1: Suma, 2: Resta, 3: Multiplicación, 4: División): ");
            opcion = scanner.nextInt();
            System.out.println("Ingrese el primer número: ");
            a = scanner.nextFloat();
            System.out.println("Ingrese el segundo número: ");
            b = scanner.nextFloat();

            switch (opcion) {
                case 1:
                    c = a + b;
                    System.out.println("El resultado de la suma es: " + c);
                    break;
                case 2:
                    c = a - b;
                    System.out.println("El resultado de la resta es: " + c);
                    break;
                case 3:
                    c = a * b;
                    System.out.println("El resultado de la multiplicación es: " + c);
                    break;
                case 4:
                    if (b != 0) {
                        c = a / b;
                        System.out.println("El resultado de la división es: " + c);
                    } else {
                        System.out.println("Error: División por cero no permitida.");
                    }
                    break;
                default:
                    System.out.println("Opción inválida. Por favor, intente nuevamente.");
            }

            System.out.println("¿Desea realizar otra operación? (1: Sí, 0: No): ");
            int continuar = scanner.nextInt();
            if (continuar == 0) {
                salir = true;
                System.out.println("Saliendo de la calculadora");
            }
        }
        scanner.close();
    }
}
