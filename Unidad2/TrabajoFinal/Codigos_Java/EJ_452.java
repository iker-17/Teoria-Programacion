import java.util.Scanner;
/*Ejercicio 452: Sistema avanzado de Control de ventas comerciales: Una institución requiere implementar un sistema integral para administrar ventas de diferentes vendedores. El propósito es analizar el rendimiento comercial, incorporando un módulo de validación de datos de entrada.
El programa debe administrar múltiples grupos organizados en grupos de 5 registros. Cada grupo tendrá registros individuales y deberá almacenar información correspondiente a total vendido, expresada en dólares.
Los valores permitidos estarán comprendidos entre 100 y 5000. Se deben validar todos los datos de entrada y controlar los errores sin perder la información previamente procesada.
Diseñe un sistema de clasificación mediante condicionales simples, dobles y múltiples. Las condiciones deberán estar anidadas para determinar diferentes categorías dependiendo del resultado obtenido, el grupo al que pertenece el registro y las condiciones de operación.
Utilice ciclos Para para recorrer todos los grupos y sus registros. Implemente un ciclo Mientras para controlar el ingreso y la validación de datos, así como un ciclo Hacer-Mientras para administrar el menú interactivo y permitir repetir operaciones hasta que el usuario decida finalizar.
Incorpore ciclos repetitivos anidados para procesar simultáneamente los grupos y sus respectivos registros. El programa deberá detectar valores extremos, comparar resultados entre grupos, calcular acumuladores independientes, identificar registros que cumplen condiciones especiales y generar estadísticas parciales.
Al finalizar cada grupo, genere un informe parcial. Al finalizar todo el proceso, presente un informe general con totales, promedios, máximos, mínimos, porcentajes, clasificaciones, registros rechazados y comparación de resultados entre grupos.
El sistema deberá permitir consultar nuevamente los resultados, realizar otra ejecución y finalizar de manera controlada. Evite divisiones entre cero, errores de límites, contadores incorrectos y acumulaciones inconsistentes.*/
public class EJ_452 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion, cantidad = 0, validos = 0, rechazados = 0, especiales = 0;
        int mejorGrupo = 0;
        double valor, mayor = 0, menor = 0;
        double suma = 0, promedio = 0, mejorPromedio = 0;
        double promedioAnterior, sumaGrupo, promedioGrupo, porcentaje;
        String clasificacion = "";
        boolean hayDatos = false;
        do {
            //Entrada
            System.out.println("1. Procesar registros");
            System.out.println("2. Consultar resultados");
            System.out.println("3. Salir");
            System.out.print("Opcion: ");
            opcion = scanner.nextInt();
            //Proceso
            switch (opcion) {
                case 1:
                    cantidad = 0;
                    while (cantidad <= 0) {
                        System.out.print("Cantidad de vendedores: ");
                        cantidad = scanner.nextInt();
                        if (cantidad <= 0) System.out.println("Ingrese una cantidad positiva");
                    }
                    validos = 0;
                    rechazados = 0;
                    especiales = 0;
                    suma = 0;
                    mayor = 0;
                    menor = 0;
                    mejorGrupo = 0;
                    mejorPromedio = 0;
                    promedioAnterior = 0;
                    int totalGrupos = (cantidad + 4) / 5;
                    for (int grupo = 1; grupo <= totalGrupos; grupo++) {
                        sumaGrupo = 0;
                        int enGrupo = 0;
                        double mayorGrupo = 0, menorGrupo = 0;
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
                            if (validos == 0) { mayor = valor; menor = valor; }
                            if (enGrupo == 0) { mayorGrupo = valor; menorGrupo = valor; }
                            if (valor > mayor) mayor = valor;
                            if (valor < menor) menor = valor;
                            if (valor > mayorGrupo) mayorGrupo = valor;
                            if (valor < menorGrupo) menorGrupo = valor;
                            suma += valor;
                            sumaGrupo += valor;
                            validos++;
                            enGrupo++;
                            if (valor < 2000) clasificacion = "Bajo";
                            else if (valor < 4000) clasificacion = "Medio";
                            else clasificacion = "Alto";
                            System.out.println("Clasificacion: " + clasificacion);
                            if (valor >= 4000) {
                                especiales++;
                                if (grupo > 1) System.out.println("Valor alto en otro grupo");
                            }
                        }
                        promedioGrupo = sumaGrupo / enGrupo;
                        System.out.println("Informe del grupo " + grupo);
                        System.out.printf("Promedio: %.2f%n", promedioGrupo);
                        System.out.println("Mayor: " + mayorGrupo + " - Menor: " + menorGrupo);
                        if (grupo == 1 || promedioGrupo > mejorPromedio) {
                            mejorPromedio = promedioGrupo;
                            mejorGrupo = grupo;
                        }
                        if (grupo > 1) {
                            if (promedioGrupo > promedioAnterior) System.out.println("Mejoro respecto al anterior");
                            else if (promedioGrupo < promedioAnterior) System.out.println("Bajo respecto al anterior");
                            else System.out.println("Igual que el anterior");
                        }
                        promedioAnterior = promedioGrupo;
                    }
                    promedio = suma / validos;
                    if (promedio < 2000) clasificacion = "Bajo";
                    else if (promedio < 4000) clasificacion = "Medio";
                    else clasificacion = "Alto";
                    porcentaje = validos * 100.0 / (validos + rechazados);
                    hayDatos = true;
                    //Salida
                    System.out.println("Informe general");
                    System.out.println("Total procesado: " + cantidad);
                    System.out.println("Validos: " + validos + " - Rechazados: " + rechazados);
                    System.out.printf("Promedio general: %.2f%n", promedio);
                    System.out.println("Mayor: " + mayor + " - Menor: " + menor);
                    System.out.printf("Porcentaje valido: %.2f%%%n", porcentaje);
                    System.out.println("Registros altos: " + especiales);
                    System.out.println("Mejor grupo: " + mejorGrupo);
                    System.out.println("Clasificacion final: " + clasificacion);
                    break;
                case 2:
                    if (hayDatos) {
                        System.out.println("Total procesado: " + cantidad);
                        System.out.println("Validos: " + validos + " - Rechazados: " + rechazados);
                        System.out.printf("Promedio general: %.2f%n", promedio);
                        System.out.println("Mejor grupo: " + mejorGrupo);
                        System.out.println("Clasificacion final: " + clasificacion);
                    } else System.out.println("Primero procese los registros");
                    break;
                case 3:
                    System.out.println("Programa finalizado");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        } while (opcion != 3);
        scanner.close();
    }
}
