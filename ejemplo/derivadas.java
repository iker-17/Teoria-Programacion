import java.util.Locale;
import java.util.Scanner;
//Programa para mostrar en el sistema hasta que el usuario no quiera continuar seleccionando la regla de las derivadas de constante, potencia, contasten por funcion, de la suma, de la resta, del producto y del cociente.
public class derivadas {

    public void ejecutar() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        char seguir;
        boolean opcionValida;
        do {
            opcionValida = false;
            do {
                System.out.println("\nREGLAS DE DERIVACION");
                System.out.println("1.Constante");
                System.out.println("2.Potencia");
                System.out.println("3.Constante por funcion");
                System.out.println("4.Suma");
                System.out.println("5.Resta");
                System.out.println("6.Producto");
                System.out.println("7.Cociente");
                System.out.print("Seleccione una opcion (1-7): ");
                if (!sc.hasNextInt()) {
                    System.out.println("Entrada invalida: debe ingresar un numero entero.");
                    sc.next();
                    continue;
                }
                opcion = sc.nextInt();
                if (opcion >= 1 && opcion <= 7) {
                    opcionValida = true;
                } else {
                    System.out.println("Opcion fuera de rango. Intente de nuevo.");
                }
            } while (!opcionValida);
            float resultado;
            switch (opcion) {
                case 1: {
                    float c = leerFloat(sc, "Ingrese el valor de la constante c: ");
                    System.out.println("Regla de la constante: d/dx(" + c + ") = 0.0");
                    break;
                }
                case 2: {
                    float n = leerFloat(sc, "Ingrese el exponente n de x^n: ");
                    if (n == 0.0f) {
                        System.out.println("Regla de la potencia: d/dx(x^0) = d/dx(1) = 0.0");
                    } else {
                        float nuevoExp = n - 1.0f;
                        System.out.println("Regla de la potencia: d/dx(x^" + n + ") = " + n + " * x^" + nuevoExp);
                    }
                    break;
                }
                case 3: {
                    float k = leerFloat(sc, "Ingrese la constante k: ");
                    float df = leerFloat(sc, "Ingrese la derivada f'(x): ");
                    resultado = k * df;
                    System.out.println("Regla constante por funcion: d/dx(k * f(x)) = " + resultado);
                    break;
                }
                case 4: {
                    float df = leerFloat(sc, "Ingrese f'(x): ");
                    float dg = leerFloat(sc, "Ingrese g'(x): ");
                    resultado = df + dg;
                    System.out.println("Regla de la suma: d/dx(f(x) + g(x)) = " + resultado);
                    break;
                }
                case 5: {
                    float df = leerFloat(sc, "Ingrese f'(x): ");
                    float dg = leerFloat(sc, "Ingrese g'(x): ");
                    resultado = df - dg;
                    System.out.println("Regla de la resta: d/dx(f(x) - g(x)) = " + resultado);
                    break;
                }
                case 6: {
                    float f = leerFloat(sc, "Ingrese f(x): ");
                    float df = leerFloat(sc, "Ingrese f'(x): ");
                    float g = leerFloat(sc, "Ingrese g(x): ");
                    float dg = leerFloat(sc, "Ingrese g'(x): ");
                    resultado = (f * dg) + (g * df);
                    System.out.println("Regla del producto: d/dx(f(x) * g(x)) = " + resultado);
                    break;
                }
                case 7: {
                    float f = leerFloat(sc, "Ingrese f(x): ");
                    float df = leerFloat(sc, "Ingrese f'(x): ");
                    float g = leerFloat(sc, "Ingrese g(x): ");
                    float dg = leerFloat(sc, "Ingrese g'(x): ");

                    if (g == 0.0f) {
                        System.out.println("Error tecnico: el denominador g(x) no puede ser 0.");
                    } else {
                        resultado = ((g * df) - (f * dg)) / (g * g);
                        System.out.println("Regla del cociente: d/dx(f(x) / g(x)) = " + resultado);
                    }
                    break;
                }
                default: {
                    System.out.println("Opcion no reconocida.");
                    break;
                }
            }
            do {
                System.out.print("¿Desea calcular otra derivada? (S/N): ");
                String resp = sc.next().trim();
                seguir = resp.isEmpty() ? ' ' : resp.charAt(0);
                if (seguir != 'S' && seguir != 's' && seguir != 'N' && seguir != 'n') {
                    System.out.println("Ingrese solo 'S' para continuar o 'N' para salir.");
                }
            } while (seguir != 'S' && seguir != 's' && seguir != 'N' && seguir != 'n');

        } while (seguir == 'S' || seguir == 's');
        System.out.println("Programa finalizado sin datos residuales.");
        sc.close();
    }
    private float leerFloat(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (sc.hasNextFloat()) {
                return sc.nextFloat();
            }
            System.out.println("Entrada invalida: ingrese un numero valido.");
            sc.next();
        }
    }
    public static void main(String[] args) {
        new derivadas().ejecutar();
    }
}
