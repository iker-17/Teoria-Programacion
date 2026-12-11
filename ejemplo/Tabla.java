import java.util.Scanner;
//Tabla de multiplicacion del numero ingresado por el usuario con un for para imprimir la tabla de multiplicar hasta el numero que el usuario quiera como variable, se puede cambiar el numero para ver la tabla de multiplicar de otro numero.
public class Tabla {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el número para la tabla de multiplicar: ");
        int num = scanner.nextInt();  
        System.out.println("Tabla de multiplicar del " + num + ":");
        System.out.print("Ingrese el límite para la tabla de multiplicar: ");
        int lim = scanner.nextInt();
        for (int i = 1; i <= lim; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
        scanner.close();
    }
}