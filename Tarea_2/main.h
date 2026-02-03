#ifndef MAIN_H
#define MAIN_H

#include "tablero.h"
#include "entidades.h"
#include "armas.h"
#include "spawn.h"

typedef struct Armas Armas;
typedef struct PoolAliens PoolAliens;

typedef struct Juego {
    struct Tablero *t; /* encapsula W/H y la politica de memoria/render */
    Armas armas;
    PoolAliens pool;
    int dificultad;
    int turno;
    int vivos;
    int jugador_x;

    //nuevos parametros añadidos para registrar eventos
    char eventos[200];
    bool event;
} Juego;

#endif /* MAIN_H */
