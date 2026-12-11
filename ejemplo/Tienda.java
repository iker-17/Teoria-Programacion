import java.util.Scanner;
import java.util.Locale;
public class Tienda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        String resumenVentas = "";
        float totalDia = 0;
        int cantVentas = 0;
        while (true) {
            System.out.print("\nCódigo de venta (o 'Fin' para terminar): ");
            String codigo = sc.nextLine();
            if (codigo.equalsIgnoreCase("Fin")) break;
            System.out.print("Nombre del cliente: ");
            String cliente = sc.nextLine();
            float totalVenta = 0;
            String detalleProductos = "";
            while (true) {
                System.out.print("Producto (o 'Fin' para cerrar venta): ");
                String producto = sc.nextLine();
                if (producto.equalsIgnoreCase("Fin")) break;
                System.out.print("Cantidad unitaria: ");
                int cantidad = Integer.parseInt(sc.nextLine());
                System.out.print("Precio unitario: ");
                float precioUnit = Float.parseFloat(sc.nextLine().replace(',', '.'));
                float precioTotal = cantidad * precioUnit;
                totalVenta += precioTotal;
                detalleProductos += "\n  - " + producto + " | Cant: " + cantidad + " | P.Unit: $" + precioUnit + " | Total: $" + precioTotal;
            }
            if (detalleProductos.isEmpty()) {
                System.out.println("Venta sin productos descartada.");
            } else {
                System.out.println("Total de la venta: $" + totalVenta);
                resumenVentas += "\nVenta [" + codigo + "] - Cliente: " + cliente + detalleProductos + "\n  Total Venta: $" + totalVenta + "\n";
                totalDia += totalVenta;
                cantVentas++;
            }
        }
        System.out.println("\n=== TODAS LAS VENTAS DEL DÍA ===" + resumenVentas);
        System.out.println("Ventas procesadas: " + cantVentas);
        System.out.println("Total de ventas del día: $" + totalDia);
        sc.close();
    }
}