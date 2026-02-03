#ifndef SPAWN_H
#define SPAWN_H
#include "entidades.h"

typedef struct Juego Juego; /* forward declaration */

typedef struct PoolAliens {
    int especial;
    int skater;
    int drone;
    int vivos_tope; /* tope de aliens simultáneos en pantalla */
} PoolAliens;

void spawn_inicio(Juego *juego);
void nuevo_spawn(Juego *juego);
void spawn_especial(Juego *juego, int x, int y);

#endif /* SPAWN_H */