#ifndef ENTIDADES_H
#define ENTIDADES_H

typedef struct Juego Juego; /* forward declaration */

typedef struct {
    int tipo;  /* tipo de alien */
    int hp;    /* vida actual */
    int x, y;  /* posición en el tablero */
    int dx;    /* dirección horizontal (zig-zag) */
} Alien;

typedef struct {
    Alien *alien;  /* NULL si la celda está vacía */
    int dano_pend; /* daño marcado a consolidar */
} Celda; 

void mover_aliens(Juego *juego);
void resolver_danos(Juego *juego);

#endif /* ENTIDADES_H */