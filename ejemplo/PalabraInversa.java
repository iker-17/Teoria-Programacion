import java.util.Scanner;
//Ingresar una palabra con string con la palabra vacia al inicio para darle la vuelta con un for y usar tambien un next
public class PalabraInversa {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese palabra: ");
        String palabra = scanner.nextLine();
        String palabraInvertida = "";
        for (int i = palabra.length() - 1; i >= 0; i--) {
            palabraInvertida += palabra.charAt(i);
        }
        System.out.println("La invertida es: " + palabraInvertida);
        scanner.close();
    }
}