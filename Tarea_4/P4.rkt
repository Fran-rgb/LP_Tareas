#lang scheme

#|
v1 : vector numérico de igual longitud que v2
v2 : vector numérico de igual longitud que v1
umbral : número real
Esta función recorre v1 y v2 en paralelo acumulando el producto punto parcial hasta detectar que esta 
suma supere al umbral, en ese caso no se evaluan los siguientes valores y se retorna el indice donde ocurrio
comenzando desde 1. En caso de no ocurrir lo dicho se retorna 0.
|#
(define (indice-corte v1 v2 umbral)
  #|
  indice : número natural que representa el indice a evaluar de ambos vectores
  suma : cantidad actual acumulada del producto punto parcial de ambos vectores.
  Esta función verifica que el indice este dentro del rango permitido, en caso de no estarlo retorna 0 y en 
  caso de estarlo hace una promesa de evaluar el siguiente producto entre los componentes del vector siguiente
  y sumar ese resultado con la cantidad acumulada actual, verifica si esta nueva suma ha superado el umbral y 
  en caso de hacerlo retorna el indice donde ocurrio (empezando de 1) y en caso de que no fuerza la siguiente iteración.
  |#
  (define (promesa indice suma)
    (cond ((= indice (vector-length v1)) 0)
          (else (delay (let ((nueva (+ suma (* (vector-ref v1 indice) (vector-ref v2 indice)))))
                         (cond ((> nueva umbral) (+ indice 1))
                               (else (force (promesa (+ indice 1) nueva)))))))))
  (force (promesa 0 0)))