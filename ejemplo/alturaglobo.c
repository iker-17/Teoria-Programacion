#include <stdio.h>
#include <math.h>
/*Hay un globo en el cielo y 2 personas lo ven de puntos distintos en el suelo y se 
necesita saber la altura del globo, la persona 1 tiene un angulo de 30°y la persona 
2 esta a 60°, la distancia entre las dos personas es de 100m. usando tang^-1 y/x*/
int main () {
    float angulo1 = 30;
    float angulo2 = 60;
    float distancia = 100;
    float altura, x1, x2;
    float radian1 = angulo1 * (3.14159 / 180);
    float radian2 = angulo2 * (3.14159 / 180);
    x1 = distancia * (tan(radian2) / (tan(radian1) + tan(radian2)));
    x2 = distancia - x1;
    altura = x1 * tan(radian1);
    printf("La altura del globo es: %.2f metros\n", altura);

    return 0;
}