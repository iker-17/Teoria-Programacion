import java.util.Scanner;

public class Tokenizar {
    //Dividir un texto en tokens, por cada coma en la frase se divida y se imprima en una nueva linea, sin usar el split, el split deberia ser a mano
    //cadena: "nagua, 1, 4, ana, brigit, guallas, 6"
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la cadena: ");
        String cadena = scanner.nextLine();
        String aux = "";
        for (int i = 0; i <= cadena.length(); i++) {
            if (cadena.charAt(i) == ',') {
                System.out.println(aux.trim());
                aux = "";
            } else {
                aux += cadena.charAt(i);
            }
        }
        scanner.close();
    }
}
