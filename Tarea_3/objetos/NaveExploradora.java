package objetos;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import player.Jugador;


//nave exploradora principal del jugador.
public class NaveExploradora extends Vehiculo implements AccesoProfundidad {
    //atributos
    private int profundidadSoportada;
    private ModuloProfundidad modulo;
    private int profundidadActual;

    /*
    * Constructor de Nave Exploradora, inicializa la mayor parte de sus parametros, dejando fuera 
      a modulo, ya que es una mejora.
    * @param No recibe parametros.
    * @return No retorna (constructor)
    */
    public NaveExploradora(){
        super();
        profundidadSoportada = 500;
        profundidadActual = 0;
    }
    /*
    * Este metodo sirve para crear un modulo profundidad para la nave de ahi conseguir profundidad extra.
    * @param No recibe parametros.
    * @return No retorna (void)
    */
    public void instalarModulo() {
        this.modulo = new ModuloProfundidad();
        this.profundidadSoportada += modulo.getProfundidadExtra();
    }
    /*
    * Este metodo retorna la profundidad Actual de la nave
    * @param No recibe parametros.
    * @return int: profundidad actual de la nave
    */
    public int getProfundidadActual(){
        return profundidadActual;
    }
    /*
    * Este metodo se encarga de cambiar la profundidad actual con una nueva profundidad recibida
    * @param profundidad: int
    * @return No retorna (void)
    */
    public void setProfundidadActual(int profundidad){
        profundidadActual = profundidad;
    }
    /*
    * Este metodo revisa si existe un item del tipo consultado en el inventario, en caso de que si le
      agrega la cantidad recibida y en caso de que no crea un nuevo item con la cantidad recibida
      para añadirlo al inventario.
    * @param tipo: ItemTipo - tipo de item
             cantidad: int  - cantidad que se busca agregar al inventario
    * @return No retorna (void)
    */
    public void sumarAItem(ItemTipo tipo, int cantidad) {
        for (Item item : this.getBodega()) {
            if (item.getTipo() == tipo) {
                item.agregarCantidad(cantidad);
                return;
            }
        }
        this.getBodega().add(new Item(tipo, cantidad));
    }
    /*
    * Este metodo revisa si existe un item del tipo consultado en el inventario, en caso de que si le
      resta la cantidad recibida y en caso de no quedar ejemplares del item se remueve de la lista 
      usando su indice.
    * @param tipo: ItemTipo - tipo de item
             cantidad: int  - cantidad que se busca agregar al inventario
    * @return No retorna (void)
    */
    public void restarAItem(ItemTipo tipo, int cantidad){
        int i = 0;
        for (Item item : this.getBodega()) {
            if (item.getTipo() == tipo) {
                item.reducirCantidad(cantidad);
                if (item.getCantidad() == 0){
                    this.getBodega().remove(i);
                }
                return;
            }
            i++;
        }
    }
    /*
    * Este metodo implementa la interfaz AccesoProfundidad, revisa que la profundidad a la que se
      que se quiere acceder pueda ser soportada por la nave y que sea mayor a 0.
    * @param requerido: int 
    * @return booolean: true si se puede acceder y false en caso contrario.
    */
    @Override
    public boolean puedeAcceder(int requerido) {
        if (requerido <= profundidadSoportada && requerido >= 0){
            return true;
        }
        return false;
    }
    /*
    * Este metodo implementa transferirObjetos de la super clase Vehiculo, distingue entre si se 
      quiere dejar recursos en la bodega de la nave o quitarlos de ahi, interactua con el jugador
      para que items y cuantos de cada uno transferir en cada caso.
    * @param jugador: Jugador
             paraNave: boolean - distingue en que sentido se quieren transferir items
             entrada: Scanner - lee las entradas del jugador
    * @return No retorna (void)
    */
    @Override
    public void transferirObjetos(Jugador jugador, boolean paraNave, Scanner entrada) {
        int i = 0;
        if (paraNave){
            List<Item> lista = jugador.getInventario();
            System.out.println("selecciona un recurso para transferir:");
            for (Item item : lista){
                System.out.println(i+1 + ") " + item);
                i++;
            }
            i++;
            System.out.println(i + ") Transferir todo");
            int umbral = i - 1;
            String accion = entrada.nextLine();
            try {
                int Accion = Integer.parseInt(accion) - 1;
                if (Accion < umbral && Accion >= 0){
                    if (lista.get(Accion).getCantidad() == 1){
                        this.sumarAItem(lista.get(Accion).getTipo(), 1);
                        jugador.restarAItem(lista.get(Accion).getTipo(), 1);
                        System.out.println("Has transferido 1 " + lista.get(Accion).getTipo());
                    } else {
                        System.out.println("¿Cuanto quieres tranferir? Max: " + lista.get(Accion).getCantidad());
                        String accion2 = entrada.nextLine();
                        try {
                            int Accion2 = Integer.parseInt(accion2);
                            if (Accion2 >= 0 && Accion2 <= lista.get(Accion).getCantidad()){
                                this.sumarAItem(lista.get(Accion).getTipo(), Accion2);
                                jugador.restarAItem(lista.get(Accion).getTipo(), Accion2);
                            }
                        }
                        catch(NumberFormatException e){
                            System.out.println("Error: elegiste una opcion inválida :c");
                        } 
                    }
                } else if (Accion == umbral){
                    for (Item item : lista){
                        this.sumarAItem(item.getTipo(), item.getCantidad());
                        jugador.restarAItem(item.getTipo(), item.getCantidad());
                    }
                    jugador.setInventario(new ArrayList<>());
                } else {
                    System.out.println("Error: elegiste una opcion inválida :c");
                }
                System.out.println("Objetos transferidos.");
            }
            catch(NumberFormatException e){
                System.out.println("Error: elegiste una opcion inválida :c");
            } 
        } else {
            System.out.println("selecciona un recurso para transferir:");
            for (Item item : this.getBodega()){
                System.out.println(i+1 + ") " + item);
                i++;
            }
            i++;
            System.out.println(i + ") Transferir todo");
            int umbral = i - 1;
            String accion = entrada.nextLine();
             try {
                int Accion = Integer.parseInt(accion) - 1;
                if (Accion < umbral && Accion >= 0){
                    if (this.getBodega().get(Accion).getCantidad() == 1){
                        jugador.sumarAItem(this.getBodega().get(Accion).getTipo(), 1);
                        this.restarAItem(this.getBodega().get(Accion).getTipo(), 1);
                        System.out.println("Has transferido 1 " + this.getBodega().get(Accion).getTipo());
                    } else {
                        System.out.println("¿Cuanto quieres tranferir? Max: " + this.getBodega().get(Accion).getCantidad());
                        String accion2 = entrada.nextLine();
                        try {
                            int Accion2 = Integer.parseInt(accion2);
                            if (Accion2 >= 0 && Accion2 <= this.getBodega().get(Accion).getCantidad()){
                                jugador.sumarAItem(this.getBodega().get(Accion).getTipo(), Accion2);
                                this.restarAItem(this.getBodega().get(Accion).getTipo(), Accion2);
                            }
                        }
                        catch(NumberFormatException e){
                            System.out.println("Error: elegiste una opcion inválida :c");
                        } 
                    }
                } else if (Accion == umbral){
                    for (Item item : this.getBodega()){
                        jugador.sumarAItem(item.getTipo(), item.getCantidad());
                    }
                    this.setBodega(new ArrayList<>());
                    System.out.println("Inventario de la Nave transferido al jugador.");
                } else {
                    System.out.println("Error: elegiste una opcion inválida :c");
                }
            }
            catch(NumberFormatException e){
                System.out.println("Error: elegiste una opcion inválida :c");
            } 
        }
    }
    /*
    * Este metodo retorna la profundidad maxima soportada por la nave exploradora.
    * @param No recibe parametros.
    * @return int: profundidad soportada.
    */
    public int getProfundidadSoportada() {
        return profundidadSoportada;
    }
    /*
    * Este metodo revisa el inventario del jugador y la bodega de la nave para verificar si es
      posible realizar una mejora de tanque, en caso de que si sea posible consume los recursos
      necesarios y muestra un mensaje de exito, en caso contrario muestra un mensaje que indica
      que faltan recursos.
    * @param jugador: Jugador
    * @return No retorna (void)
    */
    public void crearMejoraTanque(Jugador jugador){
        int piezasTanqueJ = 0;
        int piezasTanqueN = 0;
        for (Item item : jugador.getInventario()){
            if (item.getTipo() == ItemTipo.PIEZA_TANQUE){
                piezasTanqueJ += item.getCantidad();
            } 
        }
        for (Item item : this.getBodega()){
            if (item.getTipo() == ItemTipo.PIEZA_TANQUE){
                piezasTanqueN += item.getCantidad();
            }
        }
        if ((piezasTanqueJ + piezasTanqueN) == 3){
            if (piezasTanqueJ < 3){
                jugador.restarAItem(ItemTipo.PIEZA_TANQUE, piezasTanqueJ);
                this.restarAItem(ItemTipo.PIEZA_TANQUE, 3 - piezasTanqueJ);
            } else {
                jugador.restarAItem(ItemTipo.PIEZA_TANQUE, 3);
            }
            jugador.setMejoraTanque(true);
            System.out.println("Mejora tanque implementada");
        } else {
            System.out.println("No cuentas con los materiales suficientes :c");
        }
    }
    /*
    * Este metodo revisa el inventario del jugador y la bodega de la nave para verificar si es
      posible realizar una mejora de Oxigeno, en caso de que si sea posible consume los recursos
      necesarios y muestra un mensaje de exito, en caso contrario muestra un mensaje que indica
      que faltan recursos.
    * @param jugador: Jugador
    * @return No retorna (void)
    */
    public void crearMejoraOxigeno(Jugador jugador){
        int plataJ = 0;
        int plataN = 0;
        int cuarzoJ = 0;
        int cuarzoN = 0;
        for (Item item : jugador.getInventario()){
            if (item.getTipo() == ItemTipo.PLATA){
                plataJ += item.getCantidad();
            } else if (item.getTipo() == ItemTipo.CUARZO){
                cuarzoJ += item.getCantidad();
            }
        }
        for (Item item : this.getBodega()){
            if (item.getTipo() == ItemTipo.PLATA){
                plataN += item.getCantidad();
            } else if (item.getTipo() == ItemTipo.CUARZO){
                cuarzoN += item.getCantidad();
            }
        }
        if ((plataJ + plataN) >= 10 && (cuarzoJ + cuarzoN) >= 15){
            if (plataJ < 10){
                jugador.restarAItem(ItemTipo.PLATA, plataJ);
                this.restarAItem(ItemTipo.PLATA, 10 - plataJ);
            } else {
                jugador.restarAItem(ItemTipo.PLATA, 10);
            }
            if (cuarzoJ < 15){
                jugador.restarAItem(ItemTipo.CUARZO, cuarzoJ);
                this.restarAItem(ItemTipo.CUARZO, 15 - cuarzoJ);
            }
            jugador.getTanqueOxigeno().sumaACapacidadMaxima(30);
            System.out.println("Has hecho la Mejora de Oxigeno con exito");
        } else {
            System.out.println("No cuentas con los materiales suficientes :c");
        }
    }
    /*
    * Este metodo revisa el inventario del jugador y la bodega de la nave para verificar si es
      posible realizar un Traje Termico, en caso de que si sea posible consume los recursos
      necesarios y muestra un mensaje de exito, en caso contrario muestra un mensaje que indica
      que faltan recursos.
    * @param jugador: Jugador
    * @return No retorna (void)
    */
    public void crearTrajeTermico(Jugador jugador){
        int silicioJ = 0;
        int silicioN = 0;
        int oroJ = 0;
        int oroN = 0;
        int cuarzoJ = 0;
        int cuarzoN = 0;
        for (Item item : jugador.getInventario()){
            if (item.getTipo() == ItemTipo.SILICIO){
                silicioJ += item.getCantidad();
            } else if (item.getTipo() == ItemTipo.CUARZO){
                cuarzoJ += item.getCantidad();
            } else if (item.getTipo() == ItemTipo.ORO){
                oroJ += item.getCantidad();
            }
        }
        for (Item item : this.getBodega()){
            if (item.getTipo() == ItemTipo.SILICIO){
                silicioN += item.getCantidad();
            } else if (item.getTipo() == ItemTipo.CUARZO){
                cuarzoN += item.getCantidad();
            } else if (item.getTipo() == ItemTipo.ORO){
                oroN += item.getCantidad();
            }
        }
        if ((silicioJ + silicioN) >= 10 && (oroJ + oroN) >= 3 && (cuarzoJ + cuarzoN) >= 5){
            jugador.getTanqueOxigeno().sumaACapacidadMaxima(30);
            if (silicioJ < 10){
                jugador.restarAItem(ItemTipo.SILICIO, silicioJ);
                this.restarAItem(ItemTipo.SILICIO, 10 - silicioJ);
            } else {
                jugador.restarAItem(ItemTipo.SILICIO, 10);
            }
            if (oroJ < 3){
                jugador.restarAItem(ItemTipo.ORO, oroJ);
                this.restarAItem(ItemTipo.ORO, 3 - oroJ);
            } else {
                jugador.restarAItem(ItemTipo.ORO, 3);
            }
            if (cuarzoJ < 5){
                jugador.restarAItem(ItemTipo.CUARZO, cuarzoJ);
                this.restarAItem(ItemTipo.CUARZO, 5 - cuarzoJ);
            } else {
                jugador.restarAItem(ItemTipo.CUARZO, 5);
            }
            jugador.setTrajeTermico(true);
            System.out.println("Traje termico creado con exito");
        } else {
            System.out.println("No cuentas con los materiales suficientes :c");
        }
    }
    /*
    * Este metodo muestra las recetas para fabricar mejoras con sus respectivos costos, interactua
      con el usuario para que este pueda crear objetos y le muestra sus resultados.
    * @param entrada: Scanner - lee las entradas del jugador
             jugador: Jugador
    * @return No retorna (void)
    */
    public void crearObjetos(Scanner entrada, Jugador jugador){
        System.out.println("Recetas para mejoras:");
        System.out.println("1) Mejora Tanque: [PIEZA_TANQUE (x3)]");
        System.out.println("2) Mejora Oxigeno: [PLATA (x10), CUARZO (x15)]");
        System.out.println("3) Traje Termico: [SILICIO (x10), ORO (x3), CUARZO (x5)]");
        System.out.println("4) Instalar modulo: [MODULO_PROFUNDIDAD (x1)]");
        if (jugador.getTienePlanos()){
            System.out.println("5) Reparar Nave {TITANIO (x50), ACERO (x30), URANIO (x15), SULFURO (X20)}");
        }
        System.out.println("¿Que te gustaria hacer?");
        String accion = entrada.nextLine();
        try {
            int Accion = Integer.parseInt(accion);
            switch (Accion) {
                case 1:
                    this.crearMejoraTanque(jugador);
                    break;
                case 2:
                    this.crearMejoraOxigeno(jugador);
                    break;
                case 3:
                    this.crearTrajeTermico(jugador);
                    break;
                case 4: 
                    this.instalarModulo();
                    break;
                case 5: 
                    if (jugador.getTienePlanos()){
                        System.out.println("reparacion de la nave no fue implementada :C");
                    } else {
                        System.out.println("Error: elegiste una opcion inválida :c");
                    }
                default:
                    System.out.println("Error: elegiste una opcion inválida :c");
                    break;
            }
        }
        catch(NumberFormatException e){
            System.out.println("Error: elegiste una opcion inválida :c");
        } 
    }
    //clase anidada
    public class ModuloProfundidad {
        private int profundidadExtra;
        /*
        * Constructor de ModuloProfundidad, inicializa su unica variable.
        * @param No recibe parametros.
        * @return No retorna (constructor)
        */
        public ModuloProfundidad(){
            profundidadExtra = 1000;
        }
        /*
        * Este metodo retorna la profundidad extra que se consigue gracias al modulo profundidad.
        * @param No recibe parametros
        * @return int: profundidad extra.
        */
        public int getProfundidadExtra(){
            return profundidadExtra;
        }
        /*
        * metodo que aumenta la profundidad extra del modulo profundidad.
        * @param No recibe parametros
        * @return No retorna (void)
        */
        public void aumentarProfundidad() {
            profundidadExtra += 1000;
        }
    }
}