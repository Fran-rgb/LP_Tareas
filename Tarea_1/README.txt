nombre: Franco Guerrero, rol: 202473628-0

programe desde idle, por lo que si se corre desde ahí solo es necesario abrir el archivo y apretar f5.
En caso de correr el código desde una terminal se debe escribir desde la ubicación del archivo "python Juez.py".

mi código funciona con una lista de puntaje en la que el índice representa la estrofa a la que pertenece, y por lo tanto omite el índice 0. Esta ordenado por las rimas que mas puntaje dan hasta las que menos, descalificando a los pares utilizados en cada una de estas para no repetirse con la búsqueda de rimas de menor puntaje.

Hay un caso particular, que es el de rimas gemelas, tome la decision de no incluir ambos versos en las posibles rimas (variable tipo lista: candidatos) ya que ambas sumarian el mismo puntaje de rima con todos los versos que queden, dando posibles puntajes muy altos a competidores de la BlueBull que están rimando con palabras iguales y por lo tanto repitiendo rimas.
ejemplo: 
"busca en tu corazón,
o piensa algo con razón,
cuando descubro mi corazón
es porque he perdido la razón"
