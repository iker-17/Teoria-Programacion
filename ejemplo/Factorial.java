import java.util.Scanner;
import java.math.BigInteger;
//El usuario debe ingresar el numero (sin importar el tamaño del numero) para calcular el factorial usando for 
public class Factorial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese un número: ");
        int num = scanner.nextInt();
        BigInteger fact = BigInteger.ONE;
        for (int i = 1; i <= num; i++) {
            fact = fact.multiply(BigInteger.valueOf(i));
        }
        System.out.println("El factorial de " + num + " es: " + fact);
        scanner.close();
    }
}