#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include "tablero.h"
#include "main.h"
#include "entidades.h"

/*
* Nombre: mensaje
* Parámetros: 
  Juego *juego: puntero al estado actual del juego
  char *mensaje: string correspondiente de un evento que guarda un mensaje
* Retorno: no retorna (funcion void)
* Descripción: Esta funcion es utilizada para guardar los mensajes de cada evento ocurrido
  en un unico turno del juego, separando cada uno con " | " para mejor visualizacion a la hora
  de mostrarlos en pantalla.
*/
void mensaje(Juego *juego, char *mensaje) {
    //si en este turno no habia ocurrido ningun evento
    if (!juego->event){
        //definimos al string de eventos vacio
        strcpy(juego->eventos, "");
        //concadenamos el nuevo mensaje 
        strcat(juego->eventos, mensaje);
        //actualizamos el booleano
        juego->event = true;
    //si ya habia algun mensaje previo este turno
    } else {
        //concadenamos separador de mensajes
        strcat(juego->eventos, " | ");
        //concadenamos el nuevo mensaje
        strcat(juego->eventos, mensaje);
    }
}

/*
* Nombre: tablero_crear
* Parámetros: 
  int ancho: ancho del tablero a crear
  int alto: alto del tablero a crear
* Retorno: Tablero*
* Descripción: Esta funcion utiliza memoria dinamica para crear un tablero que cumpla con las
  especificaciones de ancho y alto entregadas, ademas de asignar a cada coordenada creada una 
  Celda, en las que se podran guardar aliens y daño pendiente posteriormente.
*/
Tablero* tablero_crear(int ancho, int alto) {
    //pedimos memoria dinamica para crear el tablero
    Tablero *t = malloc(sizeof(Tablero));
    //si hay un error creando el tablero se retorna NULL
    if (!t) return NULL;
    //definimos los valores basicos del tablero
    t->W = ancho;
    t->H = alto;

    //reservamos el tamaño de memoria necesario para cada columna
    t->celdas = malloc(sizeof(void**) * t->H);
    //recorremos las columnas
    for (int y = 0; y < t->H; y++) {
        //para cada columna visitada reservamos el espacio de memoria necesario para cada fila
        t->celdas[y] = malloc(sizeof(void*) * t->W);
        //recorremos la cada columna
        for (int x = 0; x < t->W; x++) {
            //en cada espacio reservamos espacio para cada Celda
            Celda *c = malloc(sizeof(Celda));
            //asignamos los valores basicos para cada celda y su ubicación
            c->alien = NULL;
            c->dano_pend = 0;
            t->celdas[y][x] = c; 
        }
    }
    //retornamos el puntero al tablero
    return t;
}

/*
* Nombre: tablero_imprimir
* Parámetros: 
  Juego *juego: puntero al estado actual del juego
* Retorno: no retorna (funcion void)
* Descripción: Esta funcion muestra en la terminal el contenido en tablero, de modo que el jugador
  pueda ver su interaccion con este y con cada alien, tambien muestra el HUD, donde aparecen las
  posibles acciones que puede hacer el jugador y los mensajes de cada evento ocurrido en cada turno.
*/
void tablero_imprimir(Juego *juego) {
    //puntero a tablero
    Tablero *t = juego->t;
    //print de separador basado en el ejemplo 
    printf("==============================\n");
    //recorremos el tablero
    for (int y = t->H - 1; y >= 0; y--) {
        for (int x = 0; x < t->W; x++) {
            //puntero a Celda visitada
            Celda *c = (Celda*) t->celdas[y][x];
            //si hay un alien en esa celda
            if (c->alien != NULL) {
                //varible para comparar que tipo de alien es
                int tipo = c->alien->tipo;
                //print personalizado para cada uno segun su tipo
                if (tipo == 0){
                    printf("[D]");
                } else if (tipo == 1){
                    printf("[E]");
                } else if (tipo == 2){
                    printf("[S]"); 
                }
            //en caso de no haber alien 
            } else {
                //print de celda vacia
                printf("[.]");
            }
        }
        //salto de linea al terminar cada linea
        printf("\n");
    }
    //recorremos una fila bajo el tablero para mostrar al jugador
    for (int x = 0; x < t->W; x++) {
        //si el jugador esta en la posicion x
        if (x == juego->jugador_x) {
            //print representativo del jugador
            printf(" ^ ");
        //si el jugador no esta en la posicion x
        } else {
            //print de espacio vacio
            printf("   ");
        }
    }
    //print de separador basado en el ejemplo
    printf("\n==============================\n");
    //variable que guarda cuantos aliens quedan actualmente en el inventario
    int restantes = juego->pool.drone + juego->pool.especial + juego->pool.skater;
    //HUD basado en el ejemplo
    printf("Turno: %d | Vivos: %d | Restantes Inv: %d ", juego->turno, juego->vivos, restantes);
    printf("| Munición (1)NOR: ∞ (2)PER: %d", juego->armas.ammo_perforador);
    printf(" (3)ESP:%d | Jugador x=%d\n", juego->armas.ammo_especial, juego->jugador_x);
    //variable booleana para caso de victoria
    bool victoria = false;
    //si no quedan aliens vivos ni en el inventario (condición de victoria)
    if (restantes == 0 && juego->vivos == 0) {
        //se guarda el mensaje de victoria
        mensaje(juego, "Victoria! Haz derrotado a todos los aliens.");
        //actualizamos el booleano
        victoria = true;
    }
    //print de mensajes del ultimo turno con eventos
    printf("Mensaje: %s\n", juego->eventos);
    //si el ultimo mensaje contiene la palabra "Derrota"
    if (strstr(juego->eventos, "Derrota") != NULL) {
        //detenemos la ejecución 
        return;
    }
    //si el jugador gano
    if (victoria) {
        //cerramos el tablero
        tablero_cerrar(t);
        //definimos el tablero como nulo
        juego->t = NULL;
        //detenemos la ejecución
        return;
    }
    //print de las accionones posibles del jugador
    printf("Acción: (a/d/1/2/3, help, q): ");
}

/*
* Nombre: tablero_cerrar
* Parámetros: 
  Tablero *t: puntero al estado actual del tablero
* Retorno: no retorna (funcion void)
* Descripción: Esta funcion es utilizada para liberar de forma segura cada celda y su contenido
  dentro del tablero usado en el juego, recorre todo el tablero liberando la memoria y al terminar
  libera la memoria del mismo tablero
*/
void tablero_cerrar(Tablero *t) {
    //recorremos cada coordenada valida
    for (int y = 0; y < t->H; y++) {
        for (int x = 0; x < t->W; x++) {
            //puntero a cada Celda visitada
            Celda *c = (Celda*) t->celdas[y][x];
            //si la celda contiene un alien
            if (c->alien){
                //liberamos la memoria asignada al alien
                free(c->alien);
            }
            //liberamos la memoria asignada a cada celda
            free(c);
        }
        //liberamos la memoria asignada a cada fila
        free(t->celdas[y]);
    }
    //liberamos la memoria asignada a las columnas
    free(t->celdas);
    //liberamos la memoria asignada al tablero
    free(t);
}