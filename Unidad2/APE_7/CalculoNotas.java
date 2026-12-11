import java.util.Scanner;

public class CalculoNotas {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double individual, grupal, evaluacionFinal, notaFinal;
        String desempeno, estado;

        // Ingreso y validacion de las tres calificaciones
        do {
            System.out.print("Evaluacion individual (0 a 10): ");
            individual = entrada.nextDouble();
            if (individual < 0 || individual > 10)
                System.out.println("La nota debe estar entre 0 y 10.");
        } while (individual < 0 || individual > 10);
        do {
            System.out.print("Trabajo grupal (0 a 10): ");
            grupal = entrada.nextDouble();
            if (grupal < 0 || grupal > 10)
                System.out.println("La nota debe estar entre 0 y 10.");
        } while (grupal < 0 || grupal > 10);
        do {
            System.out.print("Evaluacion final (0 a 10): ");
            evaluacionFinal = entrada.nextDouble();
            if (evaluacionFinal < 0 || evaluacionFinal > 10)
                System.out.println("La nota debe estar entre 0 y 10.");
        } while (evaluacionFinal < 0 || evaluacionFinal > 10);
        // Promedio
        notaFinal = individual * 0.30 + grupal * 0.30 + evaluacionFinal * 0.40;
        notaFinal = Math.round(notaFinal * 100.0) / 100.0;
        if (notaFinal >= 9) desempeno = "Excelente";
        else if (notaFinal >= 8) desempeno = "Muy bueno";
        else if (notaFinal >= 7) desempeno = "Bueno";
        else if (notaFinal >= 5) desempeno = "Regular";
        else desempeno = "Deficiente";

        if (notaFinal >= 7) estado = "Aprobado";
        else estado = "Reprobado";
        System.out.println("Notas: " + individual + ", " + grupal + ", " + evaluacionFinal);
        System.out.println("Promedio: " + notaFinal + ". Desempeño: " + desempeno);
        System.out.println("Estado: " + estado);
        if (notaFinal < 7)
            System.out.println("El estudiante requiere refuerzo académico");
        else if (notaFinal >= 9)
            System.out.println("Felicidades, tiene un rendimiento sobresaliente");
        entrada.close();
    }
}
