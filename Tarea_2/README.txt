Nombre: Franco Guerrero Gómez, Rol: 202473628-0

Para compilar se debe estar en la direccion del archivo desde la terminal, en mi caso utilizo ubuntu
y se debe escribir el comando "make", para posteriormente ejecutar el programa con el comando 
"./juego" o en caso de usar valgrind "valgrind ./juego".

Una vez iniciado el programa solo recibe los valores de entrada 'f' o la tecla Enter, de otra forma
el programa no creara el tablero y sera necesario volver a iniciar el programa para jugar (dando un
valor de entrada aceptado).

El arma especial realiza un disparo similar al del arma normal, con la particularidad de que envia 
al alien dañado a la fila mas alta, lo pense como un disparo estrategico que ayude a ganar tiempo
cuando un alien este muy cerca de llegar a la altura 0. La probabilidad de obtener munición de esta
arma al matar a un alien es de 15%.

El alien especial tiene una probabilidad del 10% de aparecer, tiene 1 hp de vida y se mueve igual 
que "Dron", cada vez que el turno sea un multiplo de 6 el alien especial que este mas cerca de la 
base se duplicara, usando el inventario de aliens siempre y cuando no se exceda del limite de alien
vivos. (el jugador podria dejar vivir aliens a proposito ese turno para evitar la duplicacion).

Los mensajes en el HUD estan limitados a anunciar unicamente los eventos del turno mas reciente en 
el que ocurrieron eventos.