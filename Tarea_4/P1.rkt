#lang scheme

#|
f : función de una variable numérica, entregada como función lambda o nombre de función definida. Debe aceptar una lectura y retornar su valor calibrado
lecturas : lista (posiblemente vacía) de números que representan intensidades/retornos del sonar.
Esta función utiliza la funcion (f x) aplicando a cada elemento x de lecturas de manera recursiva para cuando termine la recursion formar una nueva lista 
con los nuevos valores calibrados que preserva el mismo orden de aparición original.
|#
(define (calibra-simple f lecturas)
  (cond ((null? lecturas) '())
        (else (cons (f (car lecturas)) (calibra-simple f (cdr lecturas))))))

#|
f : función de una variable numérica, entregada como función lambda o nombre de función definida. Debe aceptar una lectura y retornar su valor calibrado
lecturas : lista (posiblemente vacía) de números que representan intensidades/retornos del sonar.
Esta función retorna una nueva lista con (f x) aplicado a cada elemento x de lecturas preservando el mismo orden de aparición.
|#
(define (calibra-cola f lecturas)
  #|
  restante : lista (posiblemente vacía) de números que esperan a que se le aplique la funcion f
  calibrados : lista (posiblemente vacía) de números que ya han sido calibrados por la funcion f.
  Esta función utiliza recursión de cola para llamarse a si misma e ir aplicando (f x) en cada elemento de la lista "restante",
  guarda los resultados en una nueva lista "calibrados" e invierte y retorna su valor cuando no queden elementos en la lista
  "restante".
  |#
  (define (cola restante calibrados)
    (cond ((null? restante) (reverse calibrados))
          (else (cola (cdr restante) (cons (f (car restante)) calibrados)))))
  (cola lecturas '()))