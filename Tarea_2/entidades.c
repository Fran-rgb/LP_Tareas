#include <stdlib.h>
#include <stdio.h>
#include "entidades.h"
#include "main.h"
#include "tablero.h"

/*
* Nombre: mover_aliens
* Parámetros: 
  Juego *juego: puntero al estado actual del juego
* Retorno: no retorna (funcion void)
* Descripción: esta funcion recorre el tablero para ubicar a todos los aliens, calcular su
  proxima posicion respetando el comportamiento segun tipo (drone, skater, especial), en caso
  de ser necesario resuelve colisiones y actualiza el tablero con las nuevas posiciones de los
  aliens.
*/
void mover_aliens(Juego *juego){
    //puntero a tablero
    Tablero *t = juego->t;
    //flag para indicar si se ha realizado una duplicacion de especial este turno
    bool especial_duplicado = false;
    //flag para indicar si un alien llego al final
    bool perdiste = false;
    //se recorre el tablero
    for (int y = 0; y < t->H; y++) {
        for (int x = 0; x < t->W; x++) {
            //puntero a Celda visitada
            Celda *c = (Celda*) t->celdas[y][x];
            //puntero a Alien en celda visitada
            Alien *a = c->alien;
            //si la celda no tiene alien pasamos a la siguiente iteración
            if (a == NULL) continue;  

            // calculamos próxima posición
            int nuevo_x = a->x;
            int nuevo_y = a->y;
            //si el alien es de tipo skater
            if (a->tipo == 2) {
                //probabilidad 50% para moverse izquierda o derecha
                int num = rand() % 2;
                if (num == 1){
                    nuevo_x += 1;
                } else {
                    nuevo_x -= 1;
                }
                // si choca borde, cambia dirección y baja
                if (nuevo_x < 0 || nuevo_x >= t->W) {
                    //se basa en hacia donde se movio previamente y cambia el movimiento a la direccion opuesta
                    if (num == 1){
                        nuevo_x -= 2;
                    } else {
                        nuevo_x += 2;
                    }
                }
            } 
            //todos los aliens bajan una casilla 
            nuevo_y --;

            //puntero a Celda candidata para mover al alien
            Celda *nuevo = (Celda*) t->celdas[nuevo_y][nuevo_x];
            //si la celda no tiene un alien
            if (nuevo->alien == NULL) {
                //hacemos el movimiento y actualizamos las coordenadas del alien
                nuevo->alien = a;
                a->x = nuevo_x;
                a->y = nuevo_y;
                //dejamos su anterior celda vacia 
                c->alien = NULL;
                //si el turno es multiplo de 6 y no se ha duplicado a ningun especial
                if (!especial_duplicado && juego->turno%6 == 0){
                    //verificamos que el alien sea de tipo especial
                    if (nuevo->alien->tipo == 1){
                        //si aun queda al menos un alien de tipo especial en el inventario y no se ha llegado al tope de aliens vivos
                        if (juego->pool.especial > 0 && juego->pool.vivos_tope > juego->vivos){
                            //llamamos al spawn de un nuevo especial
                            spawn_especial(juego, nuevo_x, nuevo_y);
                            //indicamos que este turno ya se realizo un duplicado de especial
                            especial_duplicado = true;
                        }
                    }
                }
            //si la celda ya tiene un alien manejamos la colision
            } else {
                //vamos en que lado del tablero estamos (izquierda o derecha)
                //si estamos en el lado izquierdo
                if (nuevo_x < t->W/2){
                    //revisamos las posiciones a un lado de la celda candidata inicial (a la derecha)
                    for (int x = nuevo_x+1; x < t->W; x++){
                        //puntero a la nueva Celda candidata
                        Celda *nuevo = (Celda*) t->celdas[nuevo_y][x];
                        //si la celda no tiene un alien
                        if (nuevo->alien == NULL) {
                            //hacemos el movimiento y actualizamos las coordenadas del alien
                            nuevo->alien = a;
                            a->x = x;
                            a->y = nuevo_y;
                            //dejamos su anterior celda vacia
                            c->alien = NULL;
                            //rompemos el ciclo
                            break;
                        }
                    }
                } else {
                    //revisamos las posiciones a un lado de la celda candidata inicial (a la izquierda)
                    for (int x = nuevo_x; x >= 0; x--){
                        //puntero a la nueva Celda candidata
                        Celda *nuevo = (Celda*) t->celdas[nuevo_y][x];
                        //si la celda no tiene un alien
                        if (nuevo->alien == NULL) {
                            //hacemos el movimiento y actualizamos las coordenadas del alien
                            nuevo->alien = a;
                            a->x = x;
                            a->y = nuevo_y;
                            //dejamos su anterior celda vacia
                            c->alien = NULL;
                            //rompemos el ciclo
                            break;
                        }
                    }
                }
            }
            //si un alien llega al final
            if (nuevo_y == 0) {
                //indicamos que el jugador perdio
                perdiste = true;
            }
        }
    }
    //si el jugador perdio
    if (perdiste){
        //guardamos el mensaje
        mensaje(juego,"¡Un alien alcanzó la base! Derrota.");
        //mostramos por ultima vez el tablero
        tablero_imprimir(juego);
        //cerramos el tablero
        tablero_cerrar(t);
        //definimos al tablero como vacio
        juego->t = NULL;
    }
}

/*
* Nombre: resolver_danos
* Parámetros: 
  Juego *juego: puntero al estado actual del juego
* Retorno: no retorna (funcion void)
* Descripción: esta funcion recorre las celdas del tablero y a los aliens en estas, con el
  fin de aplicar los daños pendientes, eliminar a un alien cuando muera y cuando esto ocurra
  entregar municion al jugador de arma perforadora y especial con una probabilidad establecida.
*/
void resolver_danos(Juego *juego) {
    //puntero a tablero
    Tablero *t = juego->t;
    //recorremos los indices X e Y del tablero
    for (int y = 0; y < t->H; y++) {
        for (int x = 0; x < t->W; x++) {
            //punto a Celda visitada
            Celda *c = (Celda*) t->celdas[y][x];
            //si hay un alien en la celda y tiene daño pendiente
            if (c->alien != NULL && c->dano_pend > 0) {
                //puntero al alien
                Alien *a = c->alien;
                //se aplica el descuento
                a->hp -= c->dano_pend;
                //reseteamos el daño pendiente a 0
                c->dano_pend = 0;
                //si el alien pierde todos sus puntos de vida
                if (a->hp <= 0) {
                    //guardamos el mensaje
                    mensaje(juego, "Alien destruido!");
                    //liberamos la memoria del alien destruido
                    free(a);
                    //establecemos su valor en vacio
                    c->alien = NULL;
                    //actualizamos la cantidad de aliens vivos
                    juego->vivos--;
                    //variable random entre 0 y 99
                    int num = rand() % 100;
                    //25% de posibilidad
                    if (num < 25){
                        //aumentamos la municion del arma perforadora y guardamos un mensaje indicandolo
                        mensaje(juego, "+1 de munición al arma perforadora");
                        juego->armas.ammo_perforador ++;
                    //15% de posibilidad
                    } else if (num < 40) {
                        //aumentamos la municion del arma especial y guardamos un mensaje indicandolo
                        mensaje(juego, "+1 de munición al arma Especial");
                        juego->armas.ammo_especial ++;
                    }
                }
            //si no habia alien o no tiene daño pendiente
            } else {
                //restablecemos el daño asignado a la celda por si a caso
                c->dano_pend = 0;
            }
        }
    }
}