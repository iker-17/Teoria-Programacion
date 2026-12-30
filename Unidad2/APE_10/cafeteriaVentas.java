import java.util.Scanner;
//Programa de cafeteria para calcular ventas de varios clientes permitiendo agregar mas productos, con validacion de entradas y sin datos basura
public class cafeteriaVentas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float totalRecaudado = 0.0f;
        int cantClientes = 0;
        //Entrada
        do {
            System.out.print("Ingrese la cantidad de clientes a atender: ");
            if (sc.hasNextInt()) {
                cantClientes = sc.nextInt();
                sc.nextLine();
                if (cantClientes < 1) {
                    System.out.println("Error: ingrese un numero entero mayor a 0.");
                }
            } else {
                System.out.println("Error: ingrese un numero entero valido.");
                sc.nextLine();
            }
        } while (cantClientes < 1);
        //Proceso
        for (int i = 1; i <= cantClientes; i++) {
            String nombre;
            do {
                System.out.print("Nombre del cliente " + i + ": ");
                nombre = sc.nextLine().trim();
                if (nombre.isEmpty()) {
                    System.out.println("Error: el nombre no puede estar vacio.");
                }
            } while (nombre.isEmpty());
            float totalCliente = 0.0f;
            String seguir;
            do {
                System.out.println("Productos: 1. Cafe ($1.50) | 2. Sandwich ($2.50) | 3. Jugo natural ($2.00)");
                int producto = 0;
                do {
                    System.out.print("Tipo de producto (1-3): ");
                    if (sc.hasNextInt()) {
                        producto = sc.nextInt();
                        sc.nextLine();
                        if (producto < 1 || producto > 3) {
                            System.out.println("Error: producto invalido. Intente de nuevo.");
                        }
                    } else {
                        System.out.println("Error: ingrese un numero entero del 1 al 3.");
                        sc.nextLine();
                    }
                } while (producto < 1 || producto > 3);
                int cantidad = 0;
                do {
                    System.out.print("Cantidad de productos: ");
                    if (sc.hasNextInt()) {
                        cantidad = sc.nextInt();
                        sc.nextLine();
                        if (cantidad < 1) {
                            System.out.println("Error: la cantidad debe ser mayor a 0.");
                        }
                    } else {
                        System.out.println("Error: ingrese un numero entero mayor a 0.");
                        sc.nextLine();
                    }
                } while (cantidad < 1);
                float precio = 0.0f;
                String nomProd = "";
                switch (producto) {
                    case 1:
                        precio = 1.50f;
                        nomProd = "Cafe";
                        break;
                    case 2:
                        precio = 2.50f;
                        nomProd = "Sandwich";
                        break;
                    case 3:
                        precio = 2.00f;
                        nomProd = "Jugo natural";
                        break;
                }
                float subtotal = precio * cantidad;
                totalCliente += subtotal;
                System.out.println("Agregado: " + cantidad + " " + nomProd + " - Valor a pagar: $" + subtotal);
                do {
                    System.out.print("Desea agregar otro producto? (S/N): ");
                    seguir = sc.nextLine().trim();
                    if (!seguir.equalsIgnoreCase("S") && !seguir.equalsIgnoreCase("N")) {
                        System.out.println("Error: ingrese solo S o N.");
                    }
                } while (!seguir.equalsIgnoreCase("S") && !seguir.equalsIgnoreCase("N"));
            } while (seguir.equalsIgnoreCase("S"));
            totalRecaudado += totalCliente;
            System.out.println("Total a pagar por " + nombre + ": $" + totalCliente);
        }
        //Salida
        System.out.println("Total recaudado: $" + totalRecaudado);
        sc.close();
    }
}
