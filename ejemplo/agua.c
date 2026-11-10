//Algoritmo para calcular la presión del agua con “n” profundidad
#include <stdio.h>
int main() {
    float profundidad, presion;
    printf("Ingrese la profundidad en metros: ");
    scanf("%f", &profundidad);
    presion = 1000.0 * 9.81 * profundidad;
    printf("La presión del agua a % .2f metros de profundidad es: %.2f \n", profundidad, presion);
    return 0;
}