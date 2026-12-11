import java.util.Scanner;
//Programa para calcular si el numero ingresado es un numero perfecto, o sea que la suma de sus divisores sea el mismo numero
public class NumeroPerfecto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un numero: ");
        int numero = sc.nextInt();
        int sumaDivisores = 0;
        for (int i = 1; i < numero; i++) {
            if (numero % i == 0) {
                sumaDivisores += i;
            }
        }
        if (sumaDivisores == numero) {
            System.out.println(numero + " es un numero perfecto");
        } else {
            System.out.println(numero + " no es un numero perfecto");
        }
        sc.close();
    }
}