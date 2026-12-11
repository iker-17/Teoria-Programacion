import java.util.Scanner;
//sistema con contraseña (la costraseña es: gatito123) de 3 intentos (usando for), si falla los 3 intentos se bloquea el sistema, si acierta se le da la bienvenida al sistema
public class clave {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String clave = "gatito123";
        int intentos = 0;
        boolean acceso = false;
        for (int i = 0; i < 3; i++) {
            System.out.print("Ingrese la contraseña: ");
            String claveIngresada = scanner.nextLine();
            if (claveIngresada.equals(clave)) {
                acceso = true;
                break;
            } else {
                intentos++;
                System.out.println("Contraseña incorrecta. Intentos restantes: " + (3 - intentos));
            }
        }
        if (acceso) {
            System.out.println("Bienvenido al sistema.");
        } else {
            System.out.println("Sistema bloqueado.");
        }
        scanner.close();
    }
}
