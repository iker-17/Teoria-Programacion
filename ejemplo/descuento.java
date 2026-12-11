import java.util.Scanner;
//Una persona realiza compras y debe ingresar el precio de cada producto, se debe calcular cuantos productos compro y el precio total, si compra mas de $100 aplicar descuento del 5%
public class descuento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int cantProd = 0;
        float total = 0.0f;
        float descuento = 0.0f;
        float precio = 0.0f;
        System.out.println("Ingrese el precio de cada producto, o 0 para terminar: ");
        while (true) {
            precio = scanner.nextFloat();
            if (precio == 0) {
                break;
            }
            cantProd++;
            total += precio;
        }
        if (total > 100) {
            descuento = total * 0.05f;
            total -= descuento;
        }
        System.out.println("Cantidad de productos comprados: " + cantProd);
        System.out.println("Precio total: $" + total);
        System.out.println("Descuento aplicado: $" + descuento);  
        scanner.close();  
    }
}