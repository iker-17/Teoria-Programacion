import java.util.Scanner;
public class     coordenadas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input;
        while (true) {
            System.out.print("Ingrese coordenadas en formato (x; y) o 'salir' para terminar: ");
            input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("salir")) {
                break;
            }
            if (input.startsWith("(") && input.endsWith(")")) {
                input = input.substring(1, input.length() - 1).trim();
            }
            int idxPuntoComa = input.indexOf(";");
            if (idxPuntoComa == -1) {
                System.out.println("Formato incorrecto.");
                continue;
            }
            double x = Double.parseDouble(input.substring(0, idxPuntoComa).trim().replace(',', '.'));
            double y = Double.parseDouble(input.substring(idxPuntoComa + 1).trim().replace(',', '.'));
            double radio = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
            double anguloRumbo = Math.toDegrees(Math.atan2(Math.abs(x), Math.abs(y)));
            String rumbo;
            String cuadrante;
            if (x > 0 && y > 0) {
                rumbo = String.format("N %.2f° E", anguloRumbo);
                cuadrante = "Cuadrante 1 (NE)";
            } else if (x < 0 && y > 0) {
                rumbo = String.format("N %.2f° O", anguloRumbo);
                cuadrante = "Cuadrante 2 (NO)";
            } else if (x < 0 && y < 0) {
                rumbo = String.format("S %.2f° O", anguloRumbo);
                cuadrante = "Cuadrante 3 (SO)";
            } else if (x > 0 && y < 0) {
                rumbo = String.format("S %.2f° E", anguloRumbo);
                cuadrante = "Cuadrante 4 (SE)";
            } else if (x == 0 && y > 0) {
                rumbo = "Norte (0°)";
                cuadrante = "Eje Y positivo";
            } else if (x == 0 && y < 0) {
                rumbo = "Sur (0°)";
                cuadrante = "Eje Y negativo";
            } else if (x > 0 && y == 0) {
                rumbo = "Este (90°)";
                cuadrante = "Eje X positivo";
            } else if (x < 0 && y == 0) {
                rumbo = "Oeste (90°)";
                cuadrante = "Eje X negativo";
            } else {
                rumbo = "0° (Origen)";
                cuadrante = "Origen (0; 0)";
            }
            System.out.printf("Coordenada geográfica: (%.2f; %s) - %s%n", radio, rumbo, cuadrante);
        }
        scanner.close();
    }
}