#lang scheme

#|
tabla : alista de pares con el formato (codigo . nombre).
codigos : lista (posiblemente vacía) de símbolos-código presentes en los planos.
Esta función utiliza "tabla" para traducir a los codigos de la lista "codigos" que cuentan con una traducción
definida en "tabla", los codigos sin traduccion son ignorados y no incluidos en el retorno. El retorno es una
lista con las traducciones definidas que conserva orden de aparición de codigos.
|#
(define (traducir-codigos tabla codigos)
  #|
  codigo : lista (posiblemente vacía) de símbolos-código que se esta buscando traducir.
  Esta función retorna la traduccion de un codigo que se sabe tiene traducción.
  |#
  (define (map_code codigo)
    (cdr (assoc codigo tabla)))
  (cond ((null? codigos) '())
  #|
  ;funcion lambda
  codigo : lista (posiblemente vacía) de símbolos-código presentes en los planos.
  Esta función se utiliza para verificar que un codigo cuente con traduccion, retorna la concurrencia de
  un codigo en "tabla" (que es visto como retorno #t) y en caso de no existir retorna #f.
  |#
  (else (let ((codigos_validos (filter (lambda (codigo) (assoc codigo tabla)) codigos)))
    (map map_code codigos_validos)))))