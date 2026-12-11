import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double n, r, resultado = 0, minimo;
        char operador;
        boolean valido = true;
        System.out.println("Operaciones: +, -, *, /");

        // DATOS
        System.out.print("Ingrese n: ");
        n = entrada.nextDouble();
        System.out.print("Ingrese r: ");
        r = entrada.nextDouble();
        System.out.print("Operador (+, -, *, /): ");
        operador = entrada.next().charAt(0);
        // OPERACIONES
        switch (operador) {
            case '+':
                resultado = n + r;
                break;
            case '-':
                resultado = n - r;
                break;
            case '*':
                resultado = n * r;
                break;
            case '/':
                if (r != 0) {
                    resultado = n / r;
                } else {
                    System.out.println("No se puede dividir entre cero");
                    valido = false;
                }
                break;
            default:
                System.out.println("Operador no valido");
                valido = false;
        }

        if (valido) {
            minimo = n;
            if (r < minimo) minimo = r;
            if (resultado < minimo) minimo = resultado;
            System.out.println("Operacion: " + n + " " + operador + " " + r + " = " + resultado);
            System.out.println("Minimo numerico: " + minimo);
        }
        entrada.close();
    }
}
