#ifndef ARMAS_H
#define ARMAS_H

#include <stdbool.h>

typedef struct Juego Juego; /* forward declaration */

typedef bool (*FuncArmas)(Juego* j);

typedef struct Armas {
    int ammo_perforador; /* arma 2 */
    int ammo_especial;   /* arma 3 */
    FuncArmas fn[3];     /* 0..2 mapean las 3 armas */
} Armas;

bool disparar_armas(Juego *juego, int arma_id);
/* Tres armas */
bool arma_normal(Juego *juego);     
bool arma_perforador(Juego *juego); 
bool arma_especial(Juego *juego);   

#endif /* ARMAS_H */