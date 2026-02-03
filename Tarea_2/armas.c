#include <stdio.h>
#include <string.h>
#include "armas.h"
#include "main.h"
#include "tablero.h"
#include "entidades.h"

/*
* Nombre: disparar_armas
* Parámetros: 
  Juego *juego: puntero al estado actual del juego, 
  int id: indice del arreglo, valido entre [0..2]
* Retorno: booleano
* Descripción: esta funcion verifica que el id sea valido dentro del arreglo de funciones fn,
  si no es valido retorna false, en caso de que si intenta dispararla y retorna el resultado;
*/
bool disparar_armas(Juego *juego, int id) {
    //id dicta el tipo de arma
    //normal
    if (id == 1) {
        //dispara arma normal
        return juego->armas.fn[0](juego);
    //perforador 
    } else if (id == 2) {
        //si queda munición
        if (juego->armas.ammo_perforador > 0) {
            //consumo munición
            juego->armas.ammo_perforador--;
            //disparo arma perforadora
            return juego->armas.fn[1](juego);
        //si no queda munición
        } else {
            return false;
        }
    //especial
    } else if (id == 3) {
        //si queda munición
        if (juego->armas.ammo_especial > 0) {
            //consumo munición
            juego->armas.ammo_especial--;
            //disparo arma especial
            return juego->armas.fn[2](juego);
        //si no queda munición
        } else {
            return false;
        }
    }
    //en caso de id inválido
    return false;
}

/*
* Nombre: arma_normal
* Parámetros: 
  Juego *juego: puntero al estado actual del juego
* Retorno: booleano
* Descripción: esta funcion dispara el arma normal, la cual busca dañar al primer
  alien de la columna del jugador y retorna true siempre que dispare (siempre).
*/
bool arma_normal(Juego *juego) {
    //puntero a tablero 
    Tablero *t = juego->t;
    //coordenada X del jugador
    int pos_x = juego->jugador_x;
    //revisamos la coordenada X para cada Y
    for (int pos_y = 0; pos_y < t->H; pos_y++) {
        //puntero a la celda visitada
        Celda *c = (Celda*) t->celdas[pos_y][pos_x];
        //si la celda tiene un alien
        if (c->alien != NULL) {
            //guardamos el mensaje
            mensaje(juego, "Disparo normal ha dañado a un alien");
            //aumentamos el daño pendiente en 1
            c->dano_pend += 1;
            //detenemos la busqueda y retornamos true
            return true;
        }
    }
    //si no se impacto a ningun alien guardamos el mensaje
    mensaje(juego, "Disparo normal ha fallado épicamente");
    return true;
}

/*
* Nombre: arma_perforador
* Parámetros: 
  Juego *juego: puntero al estado actual del juego
* Retorno: booleano
* Descripción: esta funcion dispara el arma perforadora, la cual busca dañar a todos
  los aliens de la columna del jugador y retorna true siempre que dispare (siempre).
*/
bool arma_perforador(Juego *juego) {
    //puntero a tablero
    Tablero *t = juego->t;
    //coordenada X del jugador
    int pos_x = juego->jugador_x;
    //contador de impactos
    int impactos = 0;
    //revisamos la coordenada X para cada Y
    for (int pos_y = 0; pos_y < t->H; pos_y++) {
        //puntero a la celda visitada
        Celda *c = (Celda*) t->celdas[pos_y][pos_x];
        //si la celda tiene un alien
        if (c->alien != NULL) {
            //aumentamos el daño pendiente en 1
            c->dano_pend += 1; 
            //aumentamos en 1 el contador de impactos
            impactos++;
        }
    }
    //verificamos la cantidad de impactos y le asignamos un mensaje acorde
    //en cada caso posible se retorna true
    if (impactos == 1) {
        mensaje(juego, "Disparo perforador ha dañado a un alien");
        return true;
    } else if (impactos > 1){
        mensaje(juego, "Disparo perforador ha dañado a varios aliens");
        return true;
    } else if (impactos == 0){
        mensaje(juego, "Disparo perforador ha fallado épicamente");
        return true;
    } 
    //no es posible llegar aqui, porque impactos parte en 0 y solo puede sumarse valor
    return false;
}

/*
* Nombre: arma_especial
* Parámetros: 
  Juego *juego: puntero al estado actual del juego
* Retorno: booleano
* Descripción: esta funcion dispara el arma especial, la cual busca dañar al primer
  alien de la columna del jugador y teletransportarlo a la altura maxima del tablero.
  Se retorna true siempre que dispare (siempre).
*/
bool arma_especial(Juego *juego) {
    //puntero a tablero
    Tablero *t = juego->t;
    //coordenada X del jugador
    int pos_x = juego->jugador_x;
    //revisamos la coordenada X para cada Y
    for (int pos_y = 0; pos_y < t->H; pos_y++) {
        //puntero a la celda visitada
        Celda *c = (Celda*) t->celdas[pos_y][pos_x];
        //si la celda tiene un alien
        if (c->alien != NULL) {
            //aumentamos el daño pendiente en 1
            c->dano_pend += 1;
            //revisamos la posible celda de llegada
            Celda *nueva_celda = (Celda*) t->celdas[t->H -1][pos_x];
            //si la celda de llegada no tiene ningun alien
            if (nueva_celda->alien == NULL){
                //asignamos al alien a su nueva posición y actualizamos sus coordenadas
                Alien *a = c->alien;
                nueva_celda->alien = a;
                a->x = pos_x;
                a->y = t->H -1;
                //dejamos su anterior celda vacia 
                c->alien = NULL;
            //si la celda de llegada ya tiene un alien
            } else {
                //revisamos cada X para la fila mas alta Y = H-1 
                for (int nuevo_x = 0; nuevo_x < t->W; nuevo_x++){
                    //puntero a celda visitada
                    Celda *nueva_celda = (Celda*) t->celdas[t->H-1][nuevo_x];
                    if (nueva_celda->alien == NULL){
                        //asignamos al alien a su nueva posición y actualizamos sus coordenadas
                        Alien *a = c->alien;
                        nueva_celda->alien = a;
                        a->x = nuevo_x;
                        a->y = t->H -1;
                        //dejamos su anterior celda vacia 
                        c->alien = NULL;
                        //rompemos el for para dejar de buscar
                        break;
                    }
                }
            }
            //guardamos el mensaje en caso de exito
            mensaje(juego, "Disparo Especial ha transportado y dañado a un alien");
            return true;
        }
    }
    //guardamos el mensaje en caso de fallar el disparo
    mensaje(juego, "Disparo Especial ha fallado épicamente");
    return true;
}