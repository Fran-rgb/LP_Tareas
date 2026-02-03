package player;

import java.util.ArrayList;
import java.util.List;

import objetos.Item;
import objetos.ItemTipo;
import objetos.NaveExploradora;
import objetos.AccesoProfundidad;
import entorno.Zona;
import entorno.Zonas;


public class Jugador implements AccesoProfundidad {
    //parametros
    private Oxigeno tanqueOxigeno;
    private List<Item> inventario;
    private Zonas zonas;
    private Zona ZonaActual;
    private int profundidadActual;
    private boolean tienePlanos;
    private NaveExploradora nave;
    private boolean trajeTermico;
    private boolean mejoraTanque;
    
    private String nombre;
    private boolean enNave;
    private Zona ZonaAnterior;
    private boolean enNaveEstrellada;

    /*
    * Constructor del objeto Jugador, inicializa las variables asignandoles valores
    * @param No recibe parametros.
    * @return No retorna (constructor)
    */
    public Jugador() {
        this.tanqueOxigeno = new Oxigeno();
        this.inventario = new ArrayList<>();
        this.zonas = new Zonas();
        this.ZonaActual = zonas.getZonaArrecife();
        this.profundidadActual = 0;
        this.tienePlanos = false;
        this.nave = new NaveExploradora();
        this.trajeTermico = false;
        this.mejoraTanque = false;
        this.enNave = true;
        this.ZonaAnterior = zonas.getZonaArrecife();
        this.enNaveEstrellada = false;
    }
    /*
    * Metodo que retorna el nombre del jugador.
    * @param No recibe parametros.
    * @return String: nombre.
    */
    public String getNombre() {
        return nombre;
    }
    /*
    * Metodo que reemplaza el nombre del jugador por uno nuevo recibido.
    * @param NuevoNombre: String 
    * @return No retorna (void)
    */
    public void setNombre(String NuevoNombre){
        this.nombre = NuevoNombre;
    }
    /*
    * Metodo que retorna el tanque de oxigeno del jugador.
    * @param No recibe parametros.
    * @return Oxigeno: tanque de oxigeno.
    */
    public Oxigeno getTanqueOxigeno(){
        return tanqueOxigeno;
    }
    /*
    * Metodo que retorna el inventario actual del jugador.
    * @param No recibe parametros.
    * @return List<Item>: inventario.
    */
    public List<Item> getInventario(){
        return inventario;
    }
    /*
    * Metodo que reemplaza el inventario actual del jugador por uno recibido.
    * @param inventario: List<Item> - nuevo inventario que reemplaza al actual
    * @return No retorna (void)
    */
    public void setInventario(List<Item> inventario){
        this.inventario = inventario;
    }
    /*
    * Metodo que retorna la zona en la que se encuentra el jugador.
    * @param No recibe parametros.
    * @return Zona: zona actual.
    */
    public Zona getZonaActual(){
        return ZonaActual;
    }
    /*
    * Metodo que reemplaza la zona actual del jugador por una recibida.
    * @param NuevaActual: Zona - nueva zona que reemplaza al actual.
    * @return No retorna (void)
    */
    public void setZonaActual(Zona NuevaActual){
        ZonaActual = NuevaActual;
    }
    /*
    * Metodo que retorna la profundidad actual del jugador.
    * @param No recibe parametros.
    * @return int: profundidad actual.
    */
    public int getProfundidadActual(){
        return profundidadActual;
    }
    /*
    * Metodo que reemplaza la profundidad actual por una recibida.
    * @param NuevaProfundidad: int - nueva profundidad que reemplaza la actual.
    * @return No retorna (void)
    */
    public void setProfundidadActual(int nuevaProfundidad){
        profundidadActual = nuevaProfundidad;
    }
    /*
    * Metodo que retorna el booleano tieneplanos
    * @param No recibe parametros.
    * @return boolean: parametro tienePlanos.
    */
    public boolean getTienePlanos(){
        return tienePlanos;
    }
    /*
    * Metodo que actualiza el valor de tiene planos.
    * @param tienePlanos: boolean - Nuevo valor para el parametro de mismo nombre.
    * @return No retorna (void)
    */
    public void setTienePlanos(boolean tienePlanos){
        this.tienePlanos = tienePlanos;
    }
    /*
    * Metodo que retorna la nave exploradora.
    * @param No recibe parametros
    * @return NaveExploradora: nave exploradora.
    */
    public NaveExploradora getNave(){
        return nave;
    }
    /*
    * Metodo que retorna el booleano trajeTermico
    * @param No recibe parametros.
    * @return boolean: parametro tienePlanos.
    */
    public boolean getTrajeTermico(){
        return trajeTermico;
    }
    /*
    * Metodo que actualiza el valor de traje termico en caso de haberse mejorado.
    * @param mejora: boolean - Indica si ya se realizo la mejora de traje termico.
    * @return No retorna (void)
    */
    public void setTrajeTermico(boolean mejora){
        trajeTermico = mejora;
    }
    /*
    * Metodo que retorna el booleano mejora tanque.
    * @param No recibe parametros.
    * @return boolean: mejora tanque
    */
    public boolean getMejoraTanque(){
        return mejoraTanque;
    }
    /*
    * Metodo que actualiza el valor de mejora tanque en caso de haberse mejorado.
    * @param mejora: boolean - Indica si ya se realizo la mejora de tanque.
    * @return No retorna (void)
    */
    public void setMejoraTanque(boolean mejora){
        mejoraTanque = mejora;
    }
    /*
    * Metodo que retorna el booleano enNave.
    * @param No recibe parametros.
    * @return boolean: parametro enNave.
    */
    public boolean getEnNave(){
        return enNave;
    }
    /*
    * Metodo que retorna laa ultima zona en la que estuvo el jugador.
    * @param No recibe parametros.
    * @return Zona: ultima zona en la que estuvo el jugador.
    */
    public Zona getZonaAnterior(){
        return ZonaAnterior;
    }
    /*
    * Metodo que reemplaza la zona anterior del jugador por una recibida.
    * @param anterior: Zona - Nueva zona anterior.
    * @return No retorna (void)
    */
    public void setZonaAnterior(Zona anterior){
        ZonaAnterior = anterior;
    }
    /*
    * Metodo que retorna el booleano que indica si el jugador esta en la zona NaveEstrellada.
    * @param No recibe parametros.
    * @return boolean: true si el jugador esta en nave estrellada, false en caso contrario.
    */
    public boolean getEnNaveEstrellada(){
        return enNaveEstrellada;
    }
    /*
    * Metodo que muestra por terminal los atributos actuales mas relevantes del jugador.
    * @param No recibe parametros.
    * @return No retorna (void)
    */
    public void verEstadoJugador(){
        System.out.println("Explorador: " + nombre);
        System.out.println("Oxigeno restante: " + tanqueOxigeno.getOxigenoRestante());
        System.out.println(ZonaActual.nombre);
        System.out.println("Profundidad: " + profundidadActual + " metros.");
        System.out.println("Inventario: " + inventario);
    }
    /*
    * Metodo que ubica al jugador dentro de la nave en caso de no estar ya dentro, cambiando 
      los valores de profundidad por los la nave y recargando el oxigeno.
    * @param No recibe parametros.
    * @return No retorna (void)
    */
    public void entrarNave() {
        if (enNave) {
            System.out.println("Ya estás dentro de la nave.");
        } else {
            enNave = true;
            System.out.println("Has entrado a la nave. Oxígeno recargado.");
            tanqueOxigeno.recargarCompleto();
            profundidadActual = nave.getProfundidadActual();
        }
    }
    /*
    * Metodo que ubica al jugador fuera de la nave en caso de no estar ya fuera.
    * @param No recibe parametros.
    * @return No retorna (void)
    */
    public void salirNave() {
        if (!enNave) {
            System.out.println("Ya estás fuera de la nave.");
        } else {
            enNave = false;
            System.out.println("Has salido de la nave.");
        }
    }
    /*
    * Metodo que realiza un cambio de zona actual del jugador que puede ser desde ZonaArrecife 
      hasta Nave estrellada o desde NaveEstrellada hasta ZonaArrecife, actualizando el booleano
      enNaveEstrellada en el proceso.
    * @param No recibe parametros.
    * @return No retorna (void)
    */
    public void viajeNaveEstrellada(){
        if (ZonaActual == zonas.getNaveEstrellada()){
            ZonaActual = zonas.getZonaArrecife();
            enNaveEstrellada = false;
        } else {
            ZonaActual = zonas.getNaveEstrellada();
            enNaveEstrellada = true;
        }
    }
    /*
    * Metodo que implementa la interfaz AccesoProfundidad, donde se verifica si el jugador puede 
      acceder a su destino dependiendo de la altura y de si cuenta con traje termico.
    * @param Zmin: int - altura de destino.
    * @return boolean: true si se puede acceder, false en caso contrario.
    */
    @Override
    public boolean puedeAcceder(int Zmin) {
        if (!trajeTermico){
            if (zonas.getZonaVolcanica().getProfundidadMin() <= Zmin){
                return false;
            }
        }
        return true;
    }
    /*
    * Metodo que se encarga de hacer descender a la nave, se apoya de otros metodos para verificar
      destino.
    * @param metros: int - cantidad de metros que quiere descender la nave.
    * @return No retorna (void)
    */
    public void descenderNave(int metros){
        profundidadActual += metros;
        nave.setProfundidadActual(profundidadActual);
        this.llegada(profundidadActual);
    }
    /*
    * Metodo que se encarga de hacer ascender a la nave, se apoya de otros metodos para verificar
      destino.
    * @param metros: int - cantidad de metros que quiere ascender la nave.
    * @return No retorna (void)
    */
    public void ascenderNave(int metros){
        profundidadActual -= metros;
        nave.setProfundidadActual(profundidadActual);
        this.llegada(profundidadActual);
    }
    /*
    * Metodo que se encarga de hacer descender al jugador, se apoya de otros metodos para verificar
      destino y coste en oxigeno, ademas de descontarlo del tanque.
    * @param metros: int - cantidad de metros que quiere descender el jugador.
    * @return No retorna (void)
    */
    public void descender(int metros){
        profundidadActual += metros;
        this.llegada(profundidadActual);
        float d = ZonaActual.profundidadNormalizada(profundidadActual);
        int costo = tanqueOxigeno.Cmover(d, metros);
        System.out.println("costo de descenso = " + costo);
        tanqueOxigeno.consumir02(costo);
    }
    /*
    * Metodo que se encarga de hacer ascender al jugador, se apoya de otros metodos para verificar
      destino y coste en oxigeno, ademas de descontarlo del tanque.
    * @param metros: int - cantidad de metros que quiere ascender el jugador.
    * @return No retorna (void)
    */
    public void ascender(int metros){
        profundidadActual -= metros;
        this.llegada(profundidadActual);
        float d = ZonaActual.profundidadNormalizada(profundidadActual);
        int costo = tanqueOxigeno.Cmover(d, metros);
        System.out.println("costo de ascenso = " + costo);
        tanqueOxigeno.consumir02(costo);
    }
    /*
    * Metodo que distingue si se esta o no en la nave, verifica el acceso dependiendo el caso y
      llama a la entrada de la zona destino
    * @param profundidad: int - profundidad a la que se llega en esta accion.
    * @return No retorna (void)
    */
    public void llegada(int profundidad){
        if (enNave && nave.puedeAcceder(profundidad)){
            if (profundidad <= zonas.getZonaArrecife().getProfundidadMax()){
                zonas.getZonaArrecife().entrar(this);
            } else if (profundidad <= zonas.getZonaProfunda().getProfundidadMax()){
                zonas.getZonaProfunda().entrar(this);
            } else {
                zonas.getZonaVolcanica().entrar(this);
            }
        } else if (!enNave && (this.puedeAcceder(profundidad) || nave.puedeAcceder(profundidad))){
            if (profundidad <= zonas.getZonaArrecife().getProfundidadMax()){
                zonas.getZonaArrecife().entrar(this);
            } else if (profundidad <= zonas.getZonaProfunda().getProfundidadMax()){
                zonas.getZonaProfunda().entrar(this);
            } else {
                zonas.getZonaVolcanica().entrar(this);
            }
        }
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
        for (Item item : inventario) {
            if (item.getTipo() == tipo) {
                item.agregarCantidad(cantidad);
                return;
            }
        }
        inventario.add(new Item(tipo, cantidad));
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
        for (Item item : inventario) {
            if (item.getTipo() == tipo) {
                item.reducirCantidad(cantidad);
                if (item.getCantidad() == 0){
                    inventario.remove(i);
                }
                return;
            }
            i++;
        }
    }
    /*
    * Metodo que verifica como proceder con el calculo de descuento de oxigeno dependiendo de si 
      se cuenta con mejora tanque y la profundidad actual, se apoya de otros metodos para esto.
    * @param No recibe parametros.
    * @return No retorna (void)
    */
    public void recolectarEfectos(){
        float d = ZonaActual.profundidadNormalizada(profundidadActual);
        float presion;
        if (mejoraTanque){
            presion = 0;
        } else {
            presion = ZonaActual.getPresion(d);
        }
        int costo = tanqueOxigeno.Crecolectar(d, presion);
        tanqueOxigeno.consumir02(costo);
    }
    /*
    * Metodo que verifica como proceder con el calculo de descuento de oxigeno dependiendo de si 
      se cuenta con mejora tanque y la profundidad actual, se apoya de otros metodos para esto.
    * @param No recibe parametros.
    * @return No retorna (void)
    */
    public void explorarEfectos(){
        float d = ZonaActual.profundidadNormalizada(profundidadActual);
        float presion;
        if (mejoraTanque){
            presion = 0;
        } else {
            presion = ZonaActual.getPresion(d);
        }
        int costo = tanqueOxigeno.Cexplorar(d, presion);
        tanqueOxigeno.consumir02(costo);
    }
    /*
    * Metodo que anuncia la muerte del jugador y perdida de su inventario. Dandole una nueva vida
      sin objetos dentro de la nave.
    * @param No recibe parametros.
    * @return No retorna (void)
    */
    public void ProtocoloDeMuerte(){
        System.out.println("Se ha activado el protocolo de muerte del sujeto.");
        System.out.println("Clonacion completa dentro de la nave.");
        System.out.println("Inventario Perdido.");
        this.entrarNave();
        inventario = new ArrayList<>();
    }
}