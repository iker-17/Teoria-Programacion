import java.util.Scanner;

public class Serie1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese cantidad de terminos: ");
        int cant = scanner.nextInt();
        double total = 0.0;
        int num = 1;
        int term1 = 1, term2 = 1, den = 1;
        for (int cont = 1; cont <= cant; cont++) {
            long fact = 1;
            for (int ciclo = 1; ciclo <= num; ciclo++) {
                fact *= ciclo;
            }
            if (cont == 1 || cont == 2) {
                den = 1;
            } else {
                den = term1 + term2;
                term1 = term2;
                term2 = den;
            }
            double term = (double) fact / den;
            String signo = "+";
            if (cont == 1) {
                signo = "+";
                total += term;
                System.out.print(num + "!/" + den);
            } else if (cont % 2 == 0) {
                signo = "-";
                total -= term;
                System.out.print(" - " + num + "!/" + den);
            } else {
                signo = "+";
                total += term;
                System.out.print(" + " + num + "!/" + den);
            }
            num += 2;
        }
        System.out.println("\nTotal: " + total);
        scanner.close();
    }
}