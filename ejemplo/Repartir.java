import java.util.Scanner;
//Codigo para repartir caramelos sin saber cuantos caramelos hay en total. se debe usar while para repartir hasta que se terminen las personas o los caramelos.
public class Repartir {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        int caramelos, personas, contador = 0;
        System.out.println("Ingrese la cantidad de caramelos: ");
        caramelos = sn.nextInt();
        System.out.println("Ingrese la cantidad de personas: ");
        personas = sn.nextInt();
        while (caramelos > 0 && personas > 0) {
            caramelos--;
            personas--;
            contador++;
        }
        System.out.println("Se repartieron " + contador + " caramelos.");
        sn.close();
    }
}
