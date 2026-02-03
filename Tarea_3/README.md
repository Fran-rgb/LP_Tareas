Nombre: Franco Antonio Guerrero Gómez,      Rol: 202473628-0

Instrucciones para utilizar el programa:
Se debe estar en la ubicacion del archivo donde se encuentran Main.java y Makefile, desde ahi en mi caso con ubuntu escribir en la terminal "make run", para nuevas compilaciones se puede borrar la anterior con "make clean" y repetir el proceso. El comando "make run" generara una carpeta bin, donde estaran los archivos .class con la misma estructura y organizacion que los .java

Al compilar de esta forma tambien se ejecuta el programa, donde te pedira escribir el nombre de tu personaje antes de empezar a jugar, luego de eso se puede jugar con normalidad excepto por varios detalles que señalo a continuacion: 

Cuando el jugador muere se pierde todo su inventario, por lo que si se llevan items especiales se perderan para siempre, sin forma de recuperarlos.

No fue implementada la secuencia de victoria porque no llegue a implementar el crafteo de la reparacion de la nave con los planos. 

Cuando se intenta descender mas de la profundidad permitida dentro de la nave el descenso no se lleva a cabo.

El crafteo del robot no se realizo.