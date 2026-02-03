#include <stdio.h>
#include <stdlib.h>
#include <time.h>
#include "spawn.h"       /* propio */
#include "main.h"        /* Juego, dificultad, contadores */
#include "tablero.h"     /* dimensiones, fila superior, columnas libres */
#include "entidades.h"   /* crear aliens, colocarlos en celdas */

/*
* Nombre: crear_alien
* Parámetros:
  int tipo: indica que tipo de alien se quiere crear
  int x: indica su coordenada X en el tablero
  int y: indica su coordenada Y en el tablero
* Retorno: Alien*
* Descripción: Esta funcion utiliza memoria dinamica para crear un alien del tipo asignado, con 
  sus respectivos valores y con las coordenadas asignadas al llamar la función. Esta funcion solo
  es visible desde spawn.c, por ser estatica, y es usada para reciclar codigo.
*/
static Alien* crear_alien(int tipo, int x, int y) {
    //se pide memoria dinamica para el nuevo alien
    Alien *a = malloc(sizeof(Alien));
    //se definen sus atributos basicos
    a->tipo = tipo;
    a->x = x;
    a->y = y;
    a->dx = 1;
    //si es de tipo dron
    if (tipo == 0) {
        //su hp es igual a 2
        a->hp = 2;
    //si es skater o especial
    } else {
        //su hp es igual a 1
        a->hp = 1;
    }
    //retornamos el alien creado
    return a;
}

/*
* Nombre: spawn_inicio
* Parámetros:
  Juego *juego: puntero al estado actual del juego
* Retorno: no retorna (funcion void)
* Descripción: Esta funcion define segun la dificultad del juego a los aliens disponibles en el
  inventario, tambien hace el primer spawn dentro del tablero de a cuerdo a la dificultad y
  utilizando el inventario.
*/
void spawn_inicio(Juego *juego){
    //variable para guardar la cantidad de aliens que spawnean
    int cantidad;
    //si la difultad elegida es 'facil'
    if (juego->dificultad == 0){
        //definimos el inventario
        juego->pool.drone   = 8;
        juego->pool.skater  = 4;
        juego->pool.especial= 3;
        //definimos el tope de aliens vivos
        juego->pool.vivos_tope = 6;
        //cantidad de aliens a spawnear
        cantidad = 2;
    //si la dificultad elegida es 'dificil'
    } else if (juego->dificultad == 1){
        //definimos el inventario
        juego->pool.drone   = 10;
        juego->pool.skater  = 6;
        juego->pool.especial= 4;
        //definimos el tope de aliens vivos
        juego->pool.vivos_tope = 8;
        //cantidad de aliens a spawnear
        cantidad = 3;
    }
    //no repetir los numeros aleatorios generados con rand()
    srand(time(NULL)); 
    //iteramos hasta haber hecho spawnear 'cantidad' de aliens
    int i = 0;
    while(i < cantidad) {
        //posicion aleatoria en la fila Y=H
        int pos_x = rand() % juego->t->W;
        int pos_y = juego->t->H - 1;
        //puntero a Celda candidata
        Celda *c = (Celda*) juego->t->celdas[pos_y][pos_x];
        //si celda candidata no tiene un alien
        if (c->alien == NULL) {
            //tipo de alien aleatorio
            int tipo = rand() % 3;
            //creamos el nuevo alien
            c->alien = crear_alien(tipo, pos_x, pos_y);
            //descontamos del inventario al alien del tipo utilizado
            if (tipo == 0){
                juego->pool.drone--;
            } else if (tipo == 1){
                juego->pool.especial--;
            } else {
                juego->pool.skater--;
            }
            //aumentamos la cantidad de aliens vivos
            juego->vivos++;
            //aumentamos el contador de aliens creados
            i++;
        }
    }
}

/*
* Nombre: nuevo_spawn
* Parámetros:
  Juego *juego: puntero al estado actual del juego
* Retorno: no retorna (funcion void)
* Descripción: Esta funcion crea aliens en la fila Y=0 respetando el inventario y la cantidad
  permitida de aliens con vida simultaneamente. Registra a cada uno descontando del inventario
  a los aliens creados segun el tipo y tambien aumentando la cantidad de aliens vivos.
*/
void nuevo_spawn(Juego *juego){
    //si los aliens vivos igualan al tope
    if (juego->vivos >= juego->pool.vivos_tope){
        //no spawnean nuevos aliens y retorna
        return;
    }
    //variable que contiene el inventario actual de juego
    PoolAliens pool = juego->pool;
    //si no quedan aliens en el inventario
    if (pool.drone == 0 && pool.especial == 0 && pool.skater == 0){
        //no spawnean nuevos aliens y retorna
        return;
    }
    //numero aleatorio para probabilidad
    int num = rand() % 100;
    //cantidad de aliens que deben spawnean
    int cantidad;
    //30% de probabilidad
    if (num < 30) {
        cantidad = 2;
    //70% de probabilidad
    } else {
        cantidad = 1;
    }
    //coordenada Y
    int pos_y = juego->t->H - 1;
    //ciclo for para spawnear 'cantidad' de aliens
    for (int i = 0; i < cantidad; i++) {
        //Coordenada X aleatoria
        int pos_x = rand() % juego->t->W;
        //puntero a Celda candidata
        Celda *c = (Celda*) juego->t->celdas[pos_y][pos_x];
        //si la celda candidata no tiene alien
        if (c->alien == NULL) {
            //flag para confirmar alien disponible en el inventario y su correcta creacion
            bool alien_valido = false;
            //varibale para tipo de alien
            int tipo;
            //mientras el alien no sea valido
            while (!alien_valido){
                //tipo aleatorio
                tipo = rand() % 3;
                //revisamos en cada caso su disponibilidad, 
                //en caso de estar disponible descontamos del inventario y actualizamos el booleano
                if (tipo == 0 && juego->pool.drone > 0){
                    juego->pool.drone--;
                    alien_valido = true;
                } else if (tipo == 1 && juego->pool.especial > 0){
                    juego->pool.especial--;
                    alien_valido = true;
                } else if (tipo == 2 && juego->pool.skater > 0){
                    juego->pool.skater--;
                    alien_valido = true;
                }
            }
            //creamos el alien
            c->alien = crear_alien(tipo, pos_x, pos_y);
            //aumentamos en 1 la cantidad de aliens vivos
            juego->vivos++;
        }
    }
}

/*
* Nombre: spawn_especial
* Parámetros: 
  Juego *juego: puntero al estado actual del juego
  int x: coordenada X del alien especial que se duplica
  int y: coordenada Y del alien especial que se duplica
* Retorno: no retorna (funcion void)
* Descripción: Esta funcion es utilizada para la habilidad especial del alien especial, duplica 
  a este ultimo una sola vez en una celda cercana, puede ser tanto a la izquierda como a la derecha 
  del alien original y en caso de estar estas posiciones ocupadas busca una celda cercana.
*/
void spawn_especial(Juego *juego, int x, int y) {

    //si la coordenada X esta más a la izquierda del tablero
    if (x < juego->t->W / 2) {
        //recorremos las posibles posiciones hacia la derecha
        for (int i = x+1; i < juego->t->W; i++) {
            //puntero a Celda candidata
            Celda *c = (Celda*) juego->t->celdas[y][i];
            //si la celda no contiene un alien
            if (c->alien == NULL) {
                //creamos el alien con esas coordenadas
                c->alien = crear_alien(1, i, y);
                //aumentamos la cantidad de aliens vivos
                juego->vivos++;
                //actualizamos el inventario
                juego->pool.especial --;
                //salimos de la funcion
                return;
            }
        }
    //si la coordenada X esta más a la derecha del tablero
    } else {
        //recorremos las posibles posiciones hacia la derecha
        for (int i = x-1; i >= 0; i--) {
            //puntero a Celda candidata
            Celda *c = (Celda*) juego->t->celdas[y][i];
            //si la celda no contiene un alien
            if (c->alien == NULL) {
                //creamos el alien con esas coordenadas
                c->alien = crear_alien(1, i, y);
                //aumentamos la cantidad de aliens vivos
                juego->vivos++;
                //actualizamos el inventario
                juego->pool.especial --;
                //salimos de la funcion
                return;
            }
        }
    }

    //si no se encuentra un lugar en la dirección principal, intentamos en toda la fila
    for (int i = 0; i < juego->t->W; i++) {
        //puntero a Celda candidata
        Celda *c = (Celda*) juego->t->celdas[y][i];
        //si la celda no contiene un alien
        if (c->alien == NULL) {
            //creamos el alien con esas coordenadas
            c->alien = crear_alien(1, i, y);
            //aumentamos la cantidad de aliens vivo
            juego->vivos++;
            //actualizamos el inventario
            juego->pool.especial --;
        }
    }
}
