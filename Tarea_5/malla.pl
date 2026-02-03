%Hechos obligatorios:

%asignatura(Codigo, Nombre, Creditos, SemestrePlan, Orden).
asignatura('IWI-131', 'Programación', 5, 1, 1).
asignatura('MAT-021', 'Matemáticas I', 8, 1, 2).
asignatura('FIS-100', 'Introducción a la Física', 6, 1, 3).
asignatura('HRW-132', 'Humanístico I', 3, 1, 4).
asignatura('DEW-100', 'Educación Física I', 2, 1, 5).

asignatura('QUI-010', 'Química y Sociedad', 5, 2, 6).
asignatura('MAT-022', 'Matemáticas II', 7, 2, 7).
asignatura('FIS-110', 'Física General I', 8, 2, 8).
asignatura('IWG-101', 'Introducción a la Ingeniería', 3, 2, 9).
asignatura('HRW-133', 'Humanístico II', 3, 2, 10).
asignatura('DEW-101', 'Educación Física II', 2, 2, 11).

asignatura('INF-134', 'Estructuras de Datos', 5, 3, 12).
asignatura('MAT-023', 'Matemáticas III', 7, 3, 13).
asignatura('FIS-130', 'Física General III', 8, 3, 14).
asignatura('INF-152', 'Estructuras Discretas', 5, 3, 15).
asignatura('INF-260', 'Teoría de Sistemas', 5, 3, 16).
asignatura('INF-1', 'Libre I', 2, 3, 17).

asignatura('INF-253', 'Lenguajes de Programación', 5, 4, 18).
asignatura('MAT-024', 'Matemáticas IV', 6, 4, 19).
asignatura('FIS-120', 'Física General II', 8, 4, 20).
asignatura('INF-155', 'Informática Teórica', 5, 4, 21).
asignatura('IWN-170', 'Economía IA', 5, 4, 22).
asignatura('INF-2', 'Libre II', 2, 4, 23).

asignatura('INF-239', 'Bases de Datos', 5, 5, 24).
asignatura('INF-245', 'Arquitectura y Organización de Computadores', 5, 5, 25).
asignatura('FIS-140', 'Física General IV', 8, 5, 26).
asignatura('INF-280', 'Estadística Computacional', 5, 5, 27).
asignatura('INF-270', 'Organizaciones y Sistemas de Información', 5, 5, 28).
asignatura('INF-3', 'Libre III', 2, 5, 29).

asignatura('INF-236', 'Análisis y Diseño de Software', 5, 6, 30).
asignatura('INF-246', 'Sistemas Operativos', 5, 6, 31).
asignatura('INF-276', 'Ingeniería, Informática y Sociedad', 5, 6, 32).
asignatura('INF-221', 'Algoritmos y Complejidad', 5, 6, 33).
asignatura('INF-292', 'Optimización', 5, 6, 34).
asignatura('INF-4', 'Libre IV', 2, 6, 35).

asignatura('INF-225', 'Ingeniería de Software', 5, 7, 36).
asignatura('INF-256', 'Redes de Computadores', 5, 7, 37).
asignatura('ICN-270', 'Información y Matemáticas Financieras', 5, 7, 38).
asignatura('INF-285', 'Computación Científica', 5, 7, 39).
asignatura('INF-293', 'Investigación de Operaciones', 6, 7, 40).
asignatura('INF-5', 'Libre V', 2, 7, 41).

asignatura('INF-322', 'Diseño de Interfaces Usuarias',5 , 8, 42).
asignatura('INF-343', 'Sistemas Distribuidos', 5, 8, 43).
asignatura('INF-305', 'Electivo Informática I', 5, 8, 44).
asignatura('INF-295', 'Inteligencia Artificial',5 , 8, 45).
asignatura('INF-266', 'Sistemas de Gestión', 5, 8, 46).
asignatura('INF-6', 'Libre VI', 2, 8, 47).

asignatura('INF-306', 'Electivo Informática II', 5, 9, 48).
asignatura('INF-307', 'Electivo Informática III', 5, 9, 49).
asignatura('INF-311', 'Electivo I', 5, 9, 50).
asignatura('INF-312', 'Electivo II', 5, 9, 51).
asignatura('INF-360', 'Gestión de Proyectos de Informática', 5, 9, 52).
asignatura('INF-7', 'Libre VII', 2, 9, 53).

asignatura('INF-308', 'Electivo Informática IV', 5, 10, 54).
asignatura('INF-313', 'Electivo III', 5, 10, 55).
asignatura('INF-314', 'Electivo IV', 5, 10, 56).
asignatura('INF-228', 'Taller Desarrollo de Proyecto de Informática', 10, 10, 57).
asignatura('INF-309', 'Trabajo de Título 1', 2, 10, 58).

asignatura('INF-310', 'Trabajo de Título 2', 20, 11, 59).

%prerrequisitos(Asignatura, Requisitos).
prerrequisitos('IWI-131', []).
prerrequisitos('MAT-021', []).
prerrequisitos('FIS-100', []).
prerrequisitos('HRW-132', []).
prerrequisitos('DEW-100', []).

prerrequisitos('QUI-010', []).
prerrequisitos('MAT-022', ['MAT-021']).
prerrequisitos('FIS-110', ['MAT-021', 'FIS-100']).
prerrequisitos('IWG-101', []).
prerrequisitos('HRW-133', []).
prerrequisitos('DEW-101', ['DEW-100']).

prerrequisitos('INF-134', ['IWI-131']).
prerrequisitos('MAT-023', ['MAT-022']).
prerrequisitos('FIS-130', ['MAT-022', 'FIS-110']).
prerrequisitos('INF-152', ['IWI-131', 'MAT-021']).
prerrequisitos('INF-260', ['IWG-101']).
prerrequisitos('INF-1', []).

prerrequisitos('INF-253', ['INF-134']).
prerrequisitos('MAT-024', ['MAT-023']).
prerrequisitos('FIS-120', ['MAT-022', 'FIS-110']).
prerrequisitos('INF-155', ['INF-134', 'INF-152']).
prerrequisitos('IWN-170', ['MAT-023']).
prerrequisitos('INF-2', []).

prerrequisitos('INF-239', ['INF-134']).
prerrequisitos('INF-245', ['INF-134']).
prerrequisitos('FIS-140', ['FIS-130', 'FIS-120']).
prerrequisitos('INF-280', ['IWI-131', 'MAT-023']).
prerrequisitos('INF-270', ['INF-260']).
prerrequisitos('INF-3', []).

prerrequisitos('INF-236', ['INF-253', 'INF-239']).
prerrequisitos('INF-246', ['INF-245']).
prerrequisitos('INF-276', ['INF-270']).
prerrequisitos('INF-221', ['INF-152', 'INF-253']).
prerrequisitos('INF-292', ['MAT-023']).
prerrequisitos('INF-4', []).

prerrequisitos('INF-255', ['INF-236']).
prerrequisitos('INF-256', ['INF-246']).
prerrequisitos('ICN-270', ['IWN-170']).
prerrequisitos('INF-285', ['MAT-024', 'INF-221']).
prerrequisitos('INF-293', ['INF-280', 'INF-292']).
prerrequisitos('INF-5', []).

prerrequisitos('INF-322', ['INF-225']).
prerrequisitos('INF-343', ['INF-256']).
prerrequisitos('INF-305', []).
prerrequisitos('INF-295', ['INF-221', 'INF-292']).
prerrequisitos('INF-266', ['INF-276']).
prerrequisitos('INF-6', []).

prerrequisitos('INF-306', []).
prerrequisitos('INF-307', []).
prerrequisitos('INF-311', []).
prerrequisitos('INF-312', []).
prerrequisitos('INF-360', ['INF-322', 'INF-266']).
prerrequisitos('INF-7', []).

prerrequisitos('INF-308', []).
prerrequisitos('INF-313', []).
prerrequisitos('INF-314', []).
prerrequisitos('INF-288', ['INF-360']).
prerrequisitos('INF-309', ['INF-360']).

prerrequisitos('INF-310', ['INF-288', 'INF-309']).

%requisitos_aprobados/2 recibe una lista de ramos requisito y una lista de ramos aprobados,
%de manera recursiva se asegura de que cada prerrequisito de la lista pertenezca a la lista de ramos aprobados,
%para finalmente retornar true en caso de que si pertenezca cada uno y false si uno de ellos no pertenece.
requisitos_aprobados([], _).
requisitos_aprobados([A|Resto], Aprobados) :- 
    member(A, Aprobados),
    prerrequisitos(A, Requisitos),
    requisitos_aprobados(Requisitos, Aprobados),
    requisitos_aprobados(Resto, Aprobados).
requisitos_aprobados([A|_], Aprobados) :-
    \+ member(A, Aprobados), !, false.

%habilitada/2 recibe una asignatura y una lista de ramos aprobados,
%pregunta si dicha asignatura pertence a la lista de ramos aprobados retorna false. 
%En caso contrario se asegura de que todos sus prerrequisitos sean parte de la lista de ramos aprobados, 
%retornando true en caso positivo y false en caso contrario.
habilitada(Asignatura, Aprobados) :- 
    member(Asignatura, Aprobados), !, false.
habilitada(Asignatura, Aprobados) :- 
    prerrequisitos(Asignatura, Requisitos), 
    requisitos_aprobados(Requisitos, Aprobados), !.

%busqueda/2 recibe una asignatura "Pre" y una lista de prerrequisitos,
%de manera recursiva busca los prerrequisitos de las asignaturas en la lista de prerrequisitos y pregunta en
%cada iteracion si la asignatura "Pre" forma parte de alguna de esas listas.
%Retorna true en caso de que si pertenezca a alguna y false en caso contrario.
busqueda(Pre, [A|_]) :-
    prerrequisitos(A, Requisitos),
    member(Pre, Requisitos), !.
busqueda(Pre, [A|_]) :-
    prerrequisitos(A, Requisitos), 
    busqueda(Pre, Requisitos).
busqueda(Pre, [_|Resto]) :-
    busqueda(Pre, Resto).

%es_prerrequisito/2 recibe una asignatura "Pre" y una asignatura "Asignatura",
%pregunta si la asignatura "Pre" es parte de los prerrequisitos directos de "Asignatura", en caso de serlo
%retorna true y en caso de no serlo busca si "Pre" es parte de algun prerrequisito indirecto de "Asignatura",
%donde en caso positivo retorna true y en caso contrario false.
es_prerrequisito(Pre, Asignatura) :- 
    prerrequisitos(Asignatura, Requisitos), 
    member(Pre, Requisitos), !.
es_prerrequisito(Pre, Asignatura) :- 
    prerrequisitos(Asignatura, Requisitos), 
    busqueda(Pre, Requisitos), !.

%buscar_habilitados/3 recibe una lista de asignaturas, una variable no instanciada "Candidatos" y otra lista de asignaturas "Aprobadas", 
%utiliza el predicado "habilitada/2" para revisar de forma recursiva si cada asignatura de la primera lista esta
%habilitada segun la lista "Aprobadas" y en caso de estarlo es agregada a una nueva lista de asignaturas habilitadas
%que se instancia en la variable "Candidatos".
buscar_habilitados([], [], _).
buscar_habilitados([A|Resto1], [A|Resto2], Aprobados) :-
    habilitada(A, Aprobados), !,
    buscar_habilitados(Resto1, Resto2, Aprobados).
buscar_habilitados([_|Resto1], Candidatos, Aprobados) :-
    buscar_habilitados(Resto1, Candidatos, Aprobados).

%permite_dar/3 recibe una lista de asignaturas "AprobadosPrev", una asignatura y una variable no instanciada "NuevosHabilitados", 
%revisa si la lista ya contiene a la asignatura para en ese caso instanciar la variable como una lista vacia, 
%en caso de ser una asignatura que no estaba se hara una busqueda entre todos los ramos para obtener aquellos
%que tengan de prerrequisito a la asignatura y se habiliten con la integración de la asignatura a los "AprobadosPrev".
%Instanciando finalente la lista resultante de asignaturas habilitadas en la variable "NuevosHabilitados".
permite_dar(AprobadosPrev, AsignaturaRecienAprobada, []) :-
    member(AsignaturaRecienAprobada, AprobadosPrev), !.
permite_dar(AprobadosPrev, AsignaturaRecienAprobada, NuevosHabilitados) :- 
    findall(A, prerrequisitos(A, _), Ramos), 
    %a cada ramo le pregunto si tiene de prerrequisito a la nueva, y hago una lista con los casos verdaderos.
    include(es_prerrequisito(AsignaturaRecienAprobada), Ramos, Candidatos),
    %los candidatos a nuevos habilitados son filtrados, segun esten habilitados.
    buscar_habilitados(Candidatos, NuevosHabilitados, [AsignaturaRecienAprobada | AprobadosPrev]).

%vuelve_a_ser_lista/2 recibe una lista de pares "Orden-Asignatura" y una variable no instanciada,
%de forma recursiva obtiene a las Asignaturas de cada elemento par en la lista y la instancia en una nueva lista de
%asignaturas que conserva el orden de la lista de pares, esta nueva lista se instancia en la variable.
vuelve_a_ser_lista([], []).
vuelve_a_ser_lista([_-A | Resto], [A | Resto2]) :-
    vuelve_a_ser_lista(Resto, Resto2).

%ordena/2 recibe una lista de asignaturas y una variabla no instancia "ListaOrdenada", 
%convierte a la lista en una lista de pares "Orden-Asignatura" y las ordena segun "Orden", despues convierte esa lista
%de pares en una lista con solo la instancia "Asignatura" e instancia esta nueva lista en la variable "ListaOrdenada".
ordena(ListaDesordenada, ListaOrdenada) :-
    findall(Indice-A, (member(A, ListaDesordenada), asignatura(A, _, _, _, Indice)), ParesDesordenados),
    keysort(ParesDesordenados, ParesOrdenados),
    vuelve_a_ser_lista(ParesOrdenados, ListaOrdenada).

%suma_creditos/2 recibe una lista de asignaturas, y una variable no instanciada "SumCred",
%de forma recursiva obtiene los creditos de cada asignatura en la lista y los suma, instanciando el valor de la
%suma final en la variable "SumCred".
suma_creditos([], 0).
suma_creditos([A | Resto], SumCred) :-
    asignatura(A, _, Cred, _, _),
    suma_creditos(Resto, SumaRestante),
    SumCred is SumaRestante + Cred.

%candidato_valido/3 recibe un número "MaxCred", otro número "SumaActual" y una lista de asignaturas,
%busca de entre la lista si almenos una asignatura cumple con que su credito sumado a "SumaActual" no
%sobrepasa el umbral "MaxCred", en caso de que alguna cumpla retorna true y en caso contrario retorna false.
candidato_valido(_, _, []) :- !, fail.
candidato_valido(MaxCred, SumaActual, [A|_]) :-
    asignatura(A, _, Cred, _, _),
    NuevoCred is Cred + SumaActual,
    NuevoCred =< MaxCred, !.
candidato_valido(MaxCred, SumaActual, [_|Resto]) :-
    candidato_valido(MaxCred, SumaActual, Resto).

%excluir/3 recibe 2 listas y una varible no instanciada "NuevaLista",
%recorre de manera recursiva la segunda lista preguntando si sus elementos son parte de la primera lista,
%en caso de que no sean parte son instanciados en "NuevaLista", generando asi una nueva lista con los elementos
%de la segunda lista que no estan en la primera.
excluir(_, [], []).
excluir(Lista1, [A|Resto], NuevaLista) :-
    member(A, Lista1), !,
    excluir(Lista1, Resto, NuevaLista).
excluir(Lista1, [A|Resto1], [A|Resto2]) :-
    excluir(Lista1, Resto1, Resto2).

%agregar_ramos/4 recibe dos números "SemActual" y "MaxCred", una lista de asignaturas y una variable no instanciada 
%"AsignaturasSugeridas", recorre de manera recursiva las asignaturas, instanciando en una nueva lista a aquellas que 
%cuenten con un semestre plan menor a "SemActual" y que su suma en creditos no excedan a "MaxCred" original. 
%la nueva lista resultante se instancia en la variable "Asignaturas sugeridas".
agregar_ramos(_, _, [], []).
agregar_ramos(_, 0, _, []).
agregar_ramos(SemActual, MaxCred, [A | Resto], AsignaturasSugeridas) :- 
    asignatura(A, _, Credito, SemPlan, _), 
    SemActual > SemPlan,
    Credito =< MaxCred,
    NuevoMax is  MaxCred - Credito,
    agregar_ramos(SemActual, NuevoMax, Resto, SugeridasRestantes),
    AsignaturasSugeridas = [A | SugeridasRestantes].
agregar_ramos(SemActual, MaxCred, [A | Resto], AsignaturasSugeridas) :-
    asignatura(A, _, Credito, SemPlan, _),
    SemActual > SemPlan,
    Credito > MaxCred,
    agregar_ramos(SemActual, MaxCred, Resto, AsignaturasSugeridas).
agregar_ramos(SemActual, MaxCred, [A | Resto], AsignaturasSugeridas) :- 
    asignatura(A, _, _, SemPlan, _), 
    SemActual =< SemPlan,
    agregar_ramos(SemActual, MaxCred, Resto, AsignaturasSugeridas).

%protocolo_recursion/5 recibe dos números MaxCred y SemActual, dos listas de asignaturas "RamosRestantes"
%y "SugerenciasActuales", y una variable no instanciada "AsignaturasSugeridas".
%este predicado revisa que la lista de sugerencias actuales cuente con la cantidad maxima de creditos posible y
%en caso de haber canditatos en la lista de ramos restantes que aumenten la cantidad de creditos usados, realiza 
%una llamada a agregar mas asignaturas con un nuevo umbral de creditos descontando los que ya se estan usando y 
%aumentando el semestre, volviendo a llamarse a si misma para volver a revisar si la elección de asignaturas es maxima.
%finalmente cuando ya no queden candidatos validos o no queden ramos restantes se instancia a la variable "SugerenciasActuales"
%con la lista obtenida durante la recursión.
protocolo_recursion(_, _, [], SugerenciasActuales, SugerenciasActuales).
protocolo_recursion(MaxCred, SemActual, RamosRestantes, SugerenciasActuales, AsignaturasSugeridas) :-
    suma_creditos(SugerenciasActuales, SumaActual),
    candidato_valido(MaxCred, SumaActual, RamosRestantes),
    SemSiguiente is SemActual + 1,
    CreditosRestantes is MaxCred - SumaActual,
    agregar_ramos(SemSiguiente, CreditosRestantes, RamosRestantes, NuevasSugerencias),
    append(NuevasSugerencias, SugerenciasActuales, SugerenciasCompletas),
    excluir(NuevasSugerencias, RamosRestantes, RamosRestantes2),
    protocolo_recursion(MaxCred, SemSiguiente, RamosRestantes2, SugerenciasCompletas, AsignaturasSugeridas).
protocolo_recursion(MaxCred, _, RamosRestantes, SugerenciasActuales, AsignaturasSugeridas) :-
    suma_creditos(SugerenciasActuales, SumaActual),
    \+ candidato_valido(MaxCred, SumaActual, RamosRestantes),
    AsignaturasSugeridas = SugerenciasActuales.

%siguiente_semestre/4 recibe una lista de asignaturas "Aprobados", dos números SemActual y MaxCred, y una variable 
%no instanciada "AsignaturasSugeridas".
%Este predicado filtra a todas las asignaturas que esten disponibles para darse el semestre y selecciona a un conjunto que tenga sus
%semestres lo mas antiguo disponible con respecto a "SemActual". En caso de que se necesiten mas asignaturas que las del semestre mas 
%antiguo se llama a una recursion hasta lograr que su suma de creditos individuales sea la maxima posible sin sobrepasar "MaxCred".
%Finalmente se ordena esta lista de asignaturas segun su atributo "Orden" y se instancia en la variable "AsignaturasSugeridas".
siguiente_semestre(Aprobados, SemActual, MaxCredSem, AsignaturasSugeridas) :- 
    findall(A, prerrequisitos(A, _), Ramos),
    buscar_habilitados(Ramos, Candidatos, Aprobados),
    agregar_ramos(SemActual, MaxCredSem, Candidatos, SugerenciasActuales),
    excluir(SugerenciasActuales, Candidatos, RamosRestantes),
    protocolo_recursion(MaxCredSem, SemActual, RamosRestantes, SugerenciasActuales, AsignaturasDesordenadas),
    ordena(AsignaturasDesordenadas, AsignaturasSugeridas), !.

%titulacion_optima/4 recibe una lista de asignaturas aprobadas, dos números "SemActual" y "MaxCredSem" y una variable no
%instanciada "Plan".
%Este predicado utiliza recursion para de acuerdo a las asignaturas aprobadas, el semestre actual y los creditos maximos, 
%completar el resto de la malla que quede con semestres ideales, generando una lista de elementos "sem(SemActual, Semestre)" que
%se instancia en la variable "Plan".
titulacion_optima(Aprobados, SemActual, MaxCredSem, []) :-
    \+ siguiente_semestre(Aprobados, SemActual, MaxCredSem, _).
titulacion_optima(Aprobados, SemActual, MaxCredSem, Plan) :-
    siguiente_semestre(Aprobados, SemActual, MaxCredSem, Semestre),
    append(Aprobados, Semestre, NuevosAprobados),
    SigSemestre is SemActual + 1,
    titulacion_optima(NuevosAprobados, SigSemestre, MaxCredSem, SemestresRestantes),
    Plan = [sem(SemActual, Semestre) | SemestresRestantes], !.