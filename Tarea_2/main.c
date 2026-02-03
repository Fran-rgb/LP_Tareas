#include <stdio.h>    
#include <stdlib.h> 
#include <time.h>
#include <string.h>
#include "main.h"      
#include "tablero.h"   
#include "spawn.h"
#include "entidades.h"
#include "armas.h"

/*
* Nombre: main
* Parámetros: no recibe parametros (void)
* Retorno: int = 0 si el programa corre de manera exitosa
* Descripción: esta funcion es la principal del juego, aqui se inicializa juego , se llama a 
  inicializar estructuras relevantes para su uso y se definen varios valores para el funcionamiento
  del programa. Tambien aqui esta el ciclo que interactua con el usuario y se rompe cuando el juego 
  se termina, terminando asi el programa.
*/
int main(void) {
    //creacion de variable juego
    Juego juego = {0};
    //primera interaccion con el usuario, presentando el juego
    printf("=== Space Defender (Fran version) === \n");
    printf("Controles: a/d mover | 1-Normal 2-Perforador 3-Especial | q salir | help ayuda \n");
    printf("Dificultad (f-dificil, ENTER-fácil): ");
    //char que guardara la respuesta del usuario sobre dificultad del juego
    char dificult;
    //respuesta del usuario
    scanf("%c", &dificult);
    //selección de dificultad dificil
    if (dificult == 'f'){
        //definimos los parametros adecuados para dificil
        juego.dificultad = 1;
        juego.jugador_x = 3;
        //llamamos a crear el tablero
        juego.t = tablero_crear(7, 15);
    //selección de dificultad facil
    } else if (dificult == '\n'){
        //definimos los parametros adecuados para facil
        juego.dificultad = 0;
        juego.jugador_x = 2;
        //llamamos a crear el tablero
        juego.t = tablero_crear(5, 5);
    }
    //manejamos el caso de respuesta invalida, donde no se crea un tablero
    if (!juego.t) {
        printf("Error: Respuesta invalida\n");
        return 1;
    }

    //definimos los parametros basicos del juego
    juego.turno = 1;
    juego.vivos = 0;
    //definimos cantidad inicial de munición
    juego.armas.ammo_perforador = 7;
    juego.armas.ammo_especial = 3;
    //definimos la ubicación de las funciones de disparo
    juego.armas.fn[0] = arma_normal;
    juego.armas.fn[1] = arma_perforador;
    juego.armas.fn[2] = arma_especial;
    //indicamos que en este turno no se han registrado mensajes
    juego.event = false;
    //llamamos al primer spawn, donde tambien se decide el inventario de aliens
    spawn_inicio(&juego);
    //mientras se ejecute el juego
    while (true){
        //mostramos el tablero y el HUD
        tablero_imprimir(&juego);
        //si se borra el tablero
        if (!juego.t) {
            //termina el juego
            break;
        }
        //arreglo de chars para guardar la respuesta del usuario
        char accion[20];
        //respuesta del usuario
        scanf("%s", accion);
        //si el usuario indica "help"
        if (strcmp(accion, "help") == 0){
            //imprimimos intruscciones de ayuda
            printf("\n============= Controles =============\n");
            printf("entrada : acción\n");
            printf("      a : mover izquierda\n");
            printf("      d : mover derecha\n");
            printf("      1 : disparo normal (munición infinita)\n");
            printf("      2 : disparo perforador (munición: %d)\n", juego.armas.ammo_perforador);
            printf("      3 : disparo especial (munición: %d)\n", juego.armas.ammo_especial);
            printf("      q : salir del juego\n");
            printf("   help : mostrar este menú de ayuda\n");
            printf("=======================================\n\n");
            printf("Presiona cualquier tecla para continuar\n");
            //arreglo de chars para recibir la respuesta del usuario
            char continuar[10];
            //esperamos la respuesta para continuar
            scanf("%s", continuar);
            //evitamos consumir turno
            continue; 
        //si el usuario indica "q"
        } else if (strcmp(accion, "q") == 0){
            //cerramos el tablero
            tablero_cerrar(juego.t);
            //termina el juego
            break;
        //si el usuario indica "a"
        } else if (strcmp(accion, "a") == 0){
            //si no estamos en el limite permitido
            if (!(juego.jugador_x == 0)){
                //movemos al jugador una posicion a la izquierda
                juego.jugador_x -= 1;
            }
        //si el usuario indica "d"
        } else if (strcmp(accion, "d") == 0){
            //si no estamos en el limite permitido
            if (!(juego.jugador_x+1 == juego.t->W)){
                //movemos al jugador una posicion a la derecha
                juego.jugador_x += 1;
            }
        //si el usuario indica "1"
        }else if (strcmp(accion, "1") == 0) {
            //disparamos el arma normal
            disparar_armas(&juego, 1);
        //si el usuario indica "2"
        } else if (strcmp(accion, "2") == 0) {
            //intentamos disparar arma perforadora
            //si el arma no tiene municion
            if (!disparar_armas(&juego, 2)) {
                //guardamos un mensaje indicandolo
                mensaje(&juego, "Disparo Perforador no tiene munición");
                //evitamos consumir turno
                continue;
            }
        //si el usuario indica "3"
        } else if (strcmp(accion, "3") == 0) {
            //intentamos disparar el arma especial
            //si el arma no tiene municion
            if (!disparar_armas(&juego, 3)) {
                //guardamos un mensaje indicandolo
                mensaje(&juego, "Disparo Especial no tiene munición");
                //evitamos consumir turno
                continue;
            }
        //si el usuario indica cualquier caracter o serie de caracteres invalidos
        } else {
            //guardamos un mensaje para hacerselo saber al usuario
            mensaje(&juego, "Entrada invalida, intentelo otra vez.");
            //evitamos consumir turno
            continue;
        }
        //aplicamos los daños
        resolver_danos(&juego);
        //cada 2 turnos
        if (juego.turno%2 == 0){
            //llamamos al movimiento de los aliens
            mover_aliens(&juego);
            //si se borra el tablero
            if (!juego.t) {
                //termina el juego
                break;
            }
            //llamamos al nuevo spawn de aliens
            nuevo_spawn(&juego);
        }
        //aumentamos el turno
        juego.turno += 1;
        //indicamos que en el nuevo turno no se han realizado mensajes
        juego.event = false;
    }
    //le indicamos al compilador que el programa funciona
    return 0;
}