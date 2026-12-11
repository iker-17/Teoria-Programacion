import java.util.Scanner;
/*Ejercicio 2: Control de ventas comerciales: Una organización necesita desarrollar un sistema para administrar ventas, pertenecientes a diferentes vendedores. El programa debe analizar el rendimiento comercial y realizar la siguiente actividad: validación de datos de entrada.
El sistema deberá solicitar la cantidad de vendedores que se van a procesar y posteriormente registrar grupos de 5 registros. Para cada registro deberá capturar un valor correspondiente a total vendido, expresado en dólares.
El algoritmo debe validar que los datos ingresados se encuentren entre 100 y 5000. Cuando un registro sea inválido, deberá mostrar un mensaje y solicitar nuevamente la información.
Para cada registro, determine su clasificación utilizando condiciones simples, dobles y múltiples. Además, incorpore decisiones anidadas que permitan distinguir diferentes situaciones según los valores registrados.
Utilice un ciclo Para para procesar los registros principales, un Mientras para controlar los datos válidos y un Hacer-Mientras para permitir que el usuario repita una operación cuando sea necesario.
Implemente ciclos anidados para procesar los registros agrupados y obtener resultados parciales y generales. Al finalizar, presente un informe que incluya el total procesado, cantidad de registros válidos, cantidad de registros rechazados, promedio, mayor valor, menor valor y clasificación final.*/
public class EJ_002 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int repetir, cantidad, validos, rechazados;
        double valor, mayor, menor;
        double suma, promedio, sumaGrupo;
        String clasificacion;
        do {
            //Entrada
            cantidad = 0;
            while (cantidad <= 0) {
                System.out.print("Cantidad de vendedores: ");
                cantidad = scanner.nextInt();
                if (cantidad <= 0) {
                    System.out.println("Ingrese una cantidad positiva");
                }
            }
            //Proceso
            validos = 0;
            rechazados = 0;
            suma = 0;
            mayor = 0;
            menor = 0;
            int totalGrupos = (cantidad + 4) / 5;
            for (int grupo = 1; grupo <= totalGrupos; grupo++) {
                sumaGrupo = 0;
                int enGrupo = 0;
                int limiteGrupo = 5;
                if (cantidad - validos < 5) {
                    limiteGrupo = cantidad - validos;
                }
                for (int i = 1; i <= limiteGrupo; i++) {
                    System.out.print("Ingrese total vendido del vendedor " + (validos + 1) + ": ");
                    valor = scanner.nextDouble();
                    while (valor < 100 || valor > 5000) {
                        rechazados++;
                        System.out.print("Valor invalido. Ingrese entre 100 y 5000: ");
                        valor = scanner.nextDouble();
                    }
                    if (validos == 0) {
                        mayor = valor;
                        menor = valor;
                    }
                    if (valor > mayor) mayor = valor;
                    if (valor < menor) menor = valor;
                    suma += valor;
                    sumaGrupo += valor;
                    validos++;
                    enGrupo++;
                    if (valor < 2000) clasificacion = "Bajo";
                    else if (valor < 4000) clasificacion = "Medio";
                    else clasificacion = "Alto";
                    System.out.println("Clasificacion: " + clasificacion);
                    if (valor >= 4000) {
                        if (grupo == 1) System.out.println("Valor alto en el primer grupo");
                        else System.out.println("Valor alto en otro grupo");
                    }
                }
                System.out.printf("Grupo %d - Promedio: %.2f%n", grupo, sumaGrupo / enGrupo);
            }
            promedio = suma / validos;
            if (promedio < 2000) clasificacion = "Bajo";
            else if (promedio < 4000) clasificacion = "Medio";
            else clasificacion = "Alto";
            //Salida
            System.out.println("Total procesado: " + cantidad);
            System.out.println("Validos: " + validos);
            System.out.println("Rechazados: " + rechazados);
            System.out.printf("Promedio general: %.2f%n", promedio);
            System.out.println("Mayor: " + mayor);
            System.out.println("Menor: " + menor);
            System.out.println("Clasificacion final: " + clasificacion);
            System.out.print("Desea repetir? (1=Si / 0=No): ");
            repetir = scanner.nextInt();
        } while (repetir == 1);
        scanner.close();
    }
}
