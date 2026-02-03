import re

#variables globales
#evite el uso de "[()]"  en cada string para poder concadenar facilmente las variables 
digitos = "0-9"
vocal = "AEIOU|aeiou"
vocal_acentuada = "ÁÉÍÓÚ|áéíóú"
letras = "ABCDEFGHIJKLMNÑOPQRSTUVWXYZabcdefghijklmnñopqrstuvwxyz"
string = vocal + "|" + vocal_acentuada + "|" + letras
caracteres_permitidos = "’¿’|’?’|’¡’|’!’|’,’|’.’|’;’| ’ |’-’|’(’|’)’|’:’| " + '"'
permitidos = string + caracteres_permitidos + digitos + "\n"

'''
***
candidatos : Lista de strings
rango : string
puntaje : int
pares_betados : Lista de Duplas de int's
...
***
Retorna un int 
***
Esta función a partir de una lista de candidatos confirma o niega la existencia de rimas consonantes
con un rango dado para comparar, sumando puntaje en caso de existir esta rima, actualizando con
la cantidad que corresponde sumar "puntaje" y agregando el indice del par de palabras utilizados a
una lista para que no se vuelva a utilizar este mismo par en otras rimas.
Finalmente retorna el puntaje que corresponde sumar de acuerdo a las rimas encontradas
'''
def Rimas_Consonantes(candidatos, rango, puntaje, pares_betados):
    #variable para retorno
    puntaje_sumado = 0
    #indice 1, para recorrer la lista de candidatos
    s1 = 0
    betados = []
    while s1 < len(candidatos):
        palabra_1 = candidatos[s1]
        #buscamos el sufijo de rango caracteres que cumplan con contener solo letras del tipo "string"
        sufijo_1 = re.search(r'(['+ string + ']' + rango +')$', palabra_1)
        #si el sufijo existe guardamos su valor
        if sufijo_1:
            sufijo_1 = sufijo_1.group(1)
            #indice 2, para posibles rimas con palabra_1
            s2 = s1 + 1
            while s2 < len(candidatos):
                #nos aseguramos de que la rima no este siendo repetida
                if (s1, s2) in pares_betados or (s2, s1) in pares_betados:
                    #incremento
                    s2 += 1
                    continue
                palabra_2 = candidatos[s2]
                #buscamos el sufijo de rango caracteres que cumplan con contener solo letras del tipo "string"
                sufijo_2 = re.search(r'(['+ string + ']'+ rango +')$', palabra_2)
                #si el sufijo existe guardamos su valor
                if sufijo_2:
                    sufijo_2 = sufijo_2.group(1)
                    #comparamos ambos valores
                    if sufijo_1 == sufijo_2:
                        #actualizamos el puntaje
                        puntaje_sumado += puntaje
                        #eliminamos los pares utilizados para no repetirlos en otras rimas
                        pares_betados.append((s1,s2))
                #incremento
                s2 += 1
        #incremento
        s1 += 1
    #finalmente retornamos el puntaje
    return puntaje_sumado

'''
***
candidatos : Lista de strings
umbral : int
puntaje : int
pares_betados : Lista de Duplas de int's
...
***
Retorna un int
***
Esta función a partir de una lista de candidatos confirma o niega la existencia de rimas asonantes
con un umbral dado que representa cuantas vocales finales deben coincidir, sumando puntaje en
caso de existir esta rima, actualizando con la cantidad que corresponde sumar "puntaje" y agregando
el indice del par de palabras utilizados a una lista para que no se vuelva a utilizar este mismo par en
otras rimas.
Finalmente retorna el puntaje que corresponde sumar de acuerdo a las rimas encontradas
'''
def Rimas_Asonantes(candidatos, umbral, puntaje, pares_betados):
    #variable para retorno
    puntaje_sumado = 0
    #indice 1, para recorrer la lista de candidatos
    s1 = 0
    while s1 < len(candidatos):
        palabra_1 = candidatos[s1]
        #formamos una lista con todas las vocales contenidas en la palabra
        vocales_1 = re.findall(r"[" + vocal + vocal_acentuada + "]", palabra_1)
        #verificamos que tengan suficientes vocales para comparar
        if len(vocales_1) >= umbral:
            #aislamos el sufijo de interes
            sufijo_1 = vocales_1[-umbral:]
            #indice 2, para posibles rimas con palabra_1
            s2 = s1 + 1
            while s2 < len(candidatos):
                #nos aseguramos de que la rima no este siendo repetida
                if (s1, s2) in pares_betados or (s2, s1) in pares_betados:
                    #incremento
                    s2 += 1
                    continue
                palabra_2 = candidatos[s2]
                #formamos una lista con todas las vocales contenidas en la palabra
                vocales_2 = re.findall(r"["+ vocal + vocal_acentuada + "]", palabra_2)
                #verificamos que tengan suficientes vocales para comparar
                if len(vocales_2) >= umbral:
                    #aislamos el sufijo de interes
                    sufijo_2 = vocales_2[-umbral:]
                    #comparamos ambos valores
                    if sufijo_1 == sufijo_2:
                        #actualizamos el puntaje
                        puntaje_sumado += puntaje
                        #eliminamos los pares utilizados para no repetirlos en otras rimas
                        pares_betados.append((s1,s2))
                #incremento
                s2 += 1
        #incremento
        s1 += 1
    #finalmente retornamos el puntaje
    return puntaje_sumado

'''
***
nombre_archivo : string
...
***
None
***
Esta funcion recibe el nombre de un archivo del que se asume que se podra leer su contenido,
juzga su estructura para aislar a las estrofas de 4 versos que encuentre y que cumplan con tener
caracteres permitidos para aislar de ellas sus versos y la ultima palabra de cada uno, comparando
cada par en distintas detecciones de rimas ordenadas de mayor a menor puntaje y guardando
el puntaje de cada estrofa para escribirla en un archivo generado llamado "decision.txt"
No retorna
'''
def Juez_De_Rimas(nombre_archivo):
    #abrimos el archivo asumiendo que existe
    archivo = open(nombre_archivo, "r", encoding="utf-8")

    #booleanos para juzgar la valides de un parrafo
    chars = True
    valida = True
    
    #booleanos para cada tipo de rima
    bonusflag = False
    consonante = False
    asonante = False
    gemela = False
    terminacion = False
    #diccionario para verificar palabras gemelas
    diccionario_gemela = {}

    #lista para registrar las rimas ya consideradas
    pares_betados = []
    #diccionario para registrar el puntaje asignado a cada estrofa
    puntajes = {}

    #guardamos el contenido del archivo y lo cerramos
    texto = archivo.read()
    archivo.close()
    #dividimos el texto en estrofas
    estrofas = re.split("\n\n", texto)
    #variable para saber el indice de cada estrofa
    i = 0
    #creamos el archivo "desicion.txt" para registrar los puntajes
    archivo =  open("decision.txt", "w", encoding="utf-8")
    for estrofa in estrofas:
        #aislamos la primera estrofa, correspondiente al verso de palabras bonus
        if i == 0:
            #separamos y luego guardamos las palabras bonus en una lista
            bonus = re.split(r",\s", estrofa)
        else:
            #comprobamos la validez de caracteres de la estrofa
            for character in estrofa:
                if character not in permitidos:
                    #actualizamos el booleano
                    chars = False
                    #nos detenemos si encontramos 1
                    break
            #separamos la estrofa en versos y los guardamos en una lista
            versos = re.split("\n", estrofa)
            #si la estrofa tiene caracteres invalidos o no tiene 4 versos se descalifica
            if not chars or len(versos) != 4:
                #escribimos en el archivo que la estrofa es invalida
                archivo.write("estrofa " + str(i) + ": Inválida\n")
                #reiniciamos los booleanos
                chars = True
                valida = False 
            else:
                #iniciamos la cuenta de puntaje de cada estrofa en 0
                puntajes[i] = 0
                #declaramos la lista de candidatos vacia
                candidatos = []
                #recorremos los versos
                for verso in versos:
                    #buscamos la ultima palabra del verso
                    ultima_palabra = re.findall(r"[" + string +"]+(?=[^" + string +"]*$)", verso)
                    #guardamos su valor en minusculas
                    ultima_palabra = ultima_palabra[0].lower()
                    #evitamos considerar palabras repetidas para las rimas
                    if ultima_palabra not in candidatos:
                        candidatos.append(ultima_palabra)
                    #usaremos un diccionario para encontrar las palabras gemelas
                    if ultima_palabra not in diccionario_gemela:
                        diccionario_gemela[ultima_palabra] = 0
                    else:
                        #actualizamos el booleano
                        gemela = True
                        #suma en puntaje respectivo a palabras gemelaas
                        diccionario_gemela[ultima_palabra] += 1
                        
                #revisamos el diccionario
                for llave in diccionario_gemela:
                    #suma de puntaje por palabras gemelas
                    puntajes[i] += diccionario_gemela[llave]

                #variables para guardar la suma de puntaje en casos de rima
                suma_consonante = 0
                suma_asonante = 0
                #llamamos a las funciones de rima con los candidatos a rima del parrafo actual
                #priorizamos comprobar las rimas de mayor puntaje
                suma_consonante += Rimas_Consonantes(candidatos, "{1,5}", 8, pares_betados)
                suma_asonante += Rimas_Asonantes(candidatos, 3, 8, pares_betados)

                #solo revisamos coincidencia de 3 letras y no de 4 en rimas consonantes por temas de eficiencia
                suma_consonante += Rimas_Consonantes(candidatos, "{1,3}", 5, pares_betados)
                suma_asonante += Rimas_Asonantes(candidatos, 2, 4, pares_betados)
                suma_asonante += Rimas_Asonantes(candidatos, 1, 3, pares_betados)

                #variable para la suma de puntaje de posibles rimas de terminacion 
                suma_terminacion = 0
                #para estas rimas utilizare la funcion Rimas_Consonantes por conveniencia
                suma_terminacion += Rimas_Consonantes(candidatos, "{1,2}", 2, pares_betados)

                #lista para comprobar los candidatos que presentaron rimas
                rimados = []
                #revisamos cada dupla de la lista pares_betados
                for par in pares_betados:
                    #desempaquetamos los indices
                    uno, dos = par
                    #agregamos las palabras rimadas a la nueva lista una vez cada una
                    if candidatos[uno] not in rimados:
                        rimados.append(candidatos[uno])
                    if candidatos[dos] not in rimados:
                        rimados.append(candidatos[dos])

                #comprobamos si se utilizo en las rimas una palabra bonus
                for palabra_rimada in rimados:
                    if palabra_rimada in bonus:
                        bonusflag = True
                        #basta con que exista una coincidencia 
                        break

                #revisamos cada candidato a rima
                for posible_rima in candidatos:
                    #si una palabra no hizo rima aplicamos la penalización
                    if posible_rima not in rimados:
                        puntajes[i] -= 2
                        #la penalizacion solo se aplica una vez
                        break

                #en caso de rima de terminacion actualizamos el booleano y el puntaje de la estrofa
                if suma_terminacion != 0:
                    puntajes[i] += suma_terminacion
                    terminacion = True

                #en caso de rima consonante actualizamos el booleano y el puntaje de la estrofa
                if suma_consonante != 0:
                    puntajes[i] += suma_consonante
                    consonante = True

                #en caso de rima asonante actualizamos el booleano y el puntaje de la estrofa
                if suma_asonante != 0:
                    puntajes[i] += suma_asonante
                    asonante = True

                if bonusflag:
                    #en caso de bonus sumamos 2 puntos
                    puntajes[i] += 2
                    #dividimos el puntaje en 5 y redondeamos a un decimal
                    puntajes[i] = round((puntajes[i]/5), 1)
                    #escribimos el puntaje en el archivo
                    archivo.write("estrofa " + str(i) +  ":  " + str(puntajes[i]) + "/10 (BONUS)\n")
                else:
                    #dividimos el puntaje en 5 y redondeamos a un decimal
                    puntajes[i] = round((puntajes[i]/5), 1)
                    #escribimos el puntaje en el archivo
                    archivo.write("estrofa " + str(i) +  ":  " + str(puntajes[i]) + "/10\n")
                #reinicio bonusflag
                bonusflag = False
                #escribo las rimas encontradas en el archivo manejando cada caso posible
                archivo.write("Rimas: ")
                if consonante:
                    archivo.write("consonante")
                if asonante and consonante:
                    archivo.write(", asonante")
                elif asonante:
                    archivo.write("asonante")
                if gemela and (asonante or consonante):
                    archivo.write(", gemela")
                elif gemela:
                    archivo.write("gemela")
                if terminacion and (gemela or asonante or consonante):
                    archivo.write(", terminación")
                elif terminacion:
                    archivo.write("terminación")
                #agrego al final de las rimas un salto de linea
                archivo.write("\n")
            #reincio el diccionario de gemelas a vacio
            diccionario_gemela = {}
            #reinicio los pares betados
            pares_betados = []
            #reinicio los booleanos pertenecientes a cada rima
            consonante = False
            asonante = False
            gemela = False
            terminacion = False
        #incremento
        i += 1
    #cierro el archivo
    archivo.close()
    
#llamamos a la funcion Juez_De_Rimas con el nombre del archivo a leer 
Juez_De_Rimas("estrofas.txt")
