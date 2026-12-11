import java.util.Scanner;
//Division con While
public class Division {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        int dividendo, divisor, contador = 0;
        System.out.println("Ingrese el dividendo: ");
        dividendo = sn.nextInt();
        System.out.println("Ingrese el divisor: ");
        divisor = sn.nextInt();
        while (dividendo >= divisor && divisor > 0) {
            dividendo = dividendo - divisor;
            contador++;
        }
        if (contador > 0) {
            System.out.println("El resultado de la division es: " + contador + " y el residuo es: " + dividendo);
        } else {
            System.out.println("Error: El divisor no puede ser cero.");
        }
        sn.close();
    }
}