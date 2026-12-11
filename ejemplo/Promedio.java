import java.util.Scanner;
//Calcular el promedio de edad de una cantidad indeterminada de personas (no sabemos cuantas personas van) usando while y bolean (1 para continuar, 0 para terminar). El usuario debe ingresar -1 para terminar de ingresar números.

public class Promedio {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        int option = 1;
        int contador = 0;
        int edad = 0;
        float promedio = 0.0f;
        while (option == 1) {
            System.out.println("Ingrese la edad: ");
            edad = edad + sn.nextInt();
            contador++;
            System.out.println("Presione 1 para continuar o 0 para terminar: ");
            option = sn.nextInt();
        }
        promedio = (float) edad / contador;
        System.out.println("El promedio de edad es: " + promedio);
        sn.close();
    }
}
