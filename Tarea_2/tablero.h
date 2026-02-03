#ifndef TABLERO_H
#define TABLERO_H

#include "entidades.h"

typedef struct Juego Juego; /* forward declaration */

typedef struct Tablero {
    int W, H;
    void ***celdas; /* celdas[y][x] -> (void*) que apunta a Celda* */
} Tablero;

Tablero* tablero_crear(int ancho, int alto);
void tablero_imprimir(Juego *juego);
void tablero_cerrar(Tablero *tablero);

void mensaje (Juego *juego, char *mensaje);

#endif /* TABLERO_H */
