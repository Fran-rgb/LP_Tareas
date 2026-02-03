#lang scheme

#|
recurso : símbolo que identifica el recurso.
escaneo : símbolo o lista (posiblemente anidada) de símbolos y/o sublistas que modela la jerarquía de lecturas del radar.
Esta función analiza y recorre toda la estructura de escaneo y retorna el total de ocurrencias del recurso "recurso".
|#
(define (radar-detecta recurso escaneo)
  #|
  scan : símbolo o lista (posiblemente anidada) de símbolos y/o sublistas que se esta analizando.
  contador : variable para actualizar la cantidad de ocurrencias de "recurso" en la recursión.
  Esta función averigua la estructura de scan a medida que la recorre con recursion de cola, en este
  recorrido busca ocurrencias de "recurso" y agrega por cada una un numero a "contador". Retorna finalmente
  esta cantidad de ocurrencias.
  |#
  (define (protocolo_lista scan contador)
    (cond ((eq? scan recurso) 1)
          ((symbol? scan) 0)
          ((null? scan) contador)
          ((list? (car scan)) (protocolo_lista (cdr scan) (+ contador (protocolo_lista (car scan) 0))))
          ((eq? (car scan) recurso) (protocolo_lista (cdr scan) (+ contador 1)))
          (else (protocolo_lista (cdr scan) contador))))
  
  (protocolo_lista escaneo 0))