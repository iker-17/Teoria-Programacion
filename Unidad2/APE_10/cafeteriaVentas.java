import java.util.Scanner;
// Programa de cafeteria para calcular el valor a pagar de cada cliente segun el producto y cantidad, validando el producto y mostrando el total recaudado
public class cafeteriaVentas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float totalRecaudado = 0.0f;
        // Entrada
        System.out.print("Ingrese la cantidad de clientes a atender: ");
        int cantClientes = sc.nextInt();
        sc.nextLine();
        // Proceso
        for (int i = 1; i <= cantClientes; i++) {
            System.out.print("Nombre del cliente " + i + ": ");
            String nombre = sc.nextLine();
            int producto;
            do {
                System.out.print("Tipo de producto (1=Cafe, 2=Sandwich, 3=Jugo natural): ");
                producto = sc.nextInt();
                if (producto < 1 || producto > 3) {
                    System.out.println("Error: producto invalido. Intente de nuevo.");
                }
            } while (producto < 1 || producto > 3);
            System.out.print("Cantidad de productos: ");
            int cantidad = sc.nextInt();
            sc.nextLine();
            float precio = 0.0f;
            if (producto == 1) {
                precio = 1.50f;
            } else if (producto == 2) {
                precio = 2.50f;
            } else {
                precio = 2.00f;
            }
            float valorPagar = precio * cantidad;
            totalRecaudado += valorPagar;
            System.out.println("Cliente: " + nombre + " - Valor a pagar: $" + valorPagar);
        }
        // Salida
        System.out.println("Total recaudado: $" + totalRecaudado);
        sc.close();
    }
}
