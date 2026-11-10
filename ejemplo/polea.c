/*Una cuerda de longitud de 10m tiene un extremo sujeto una carga, y el otro extremo pasa por una polea móvil y termina en un punto fijo. Cuanta longitud de cuerda esta en cada extremo, tanto en la fija como en la móvil.
extremoMovido= (longitudTotal*(cantidadPoleas/2)), el (cantidadPoleas/2) se debe calcular por la cantidad de poleas y las variables y longitud cantidad de poleas deben ser ingresadas por el usuario*/
#include <stdio.h>
int main() {
    float longitudTotal, y, cantidadPoleas, longitudFija, longitudMovil;
    scanf("%f", &longitudTotal);
    scanf("%f", &y);
    scanf("%f", &cantidadPoleas);
    longitudMovil = (longitudTotal / (2.0f * cantidadPoleas));
    longitudFija = longitudTotal - longitudMovil;
    printf("Longitud en el extremo fijo: %.2f metros\n", longitudFija);
    printf("Longitud en el extremo móvil: %.2f metros\n", longitudMovil);
    return 0;
}