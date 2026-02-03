package entorno;

import java.util.EnumSet;
import java.util.Scanner;

import objetos.ItemTipo;
import player.Jugador;

/**
 * Clase abstracta que representa una zona del entorno submarino.
 */
public abstract class Zona {
    public String nombre;
    private int profundidadMin;
    private int profundidadMax;
    private EnumSet<ItemTipo> recursos;

    protected int nmin;
    protected int nmax; 
    
    /*
    * Este constructor pertencece a la super clase Zona, que espera los valores de una subclase
      para inicializar los valores aqui.
    * @param Sin parametros.
    * @return Sin retorno (constructor)
    */
    public Zona(String nombre, int profundidadMin, int profundidadMax, EnumSet<ItemTipo> recursos){
        this.nombre = nombre;
        this.profundidadMin = profundidadMin;
        this.profundidadMax = profundidadMax;
        this.recursos = recursos;
    }
    /*
    * Metodo para obtener la profundidad maxima de la zona.
    * @param Sin parametros.
    * @return int: profundidad maxima de la zona.
    */
    public int getProfundidadMax(){
        return profundidadMax;
    }
    /*
    * Metodo para obtener la profundidad minima de la zona.
    * @param Sin parametros.
    * @return int: profundidad minima de la zona.
    */
    public int getProfundidadMin(){
        return profundidadMin;
    }
    /*
    * Metodo para obtener la lista de recursos de la zona.
    * @param Sin parametros.
    * @return EnumSet<ItemTipo>: lista de recursos de la zona.
    */
    public EnumSet<ItemTipo> getRecursos(){
        return recursos;
    }
    /*
    * Este metodo muestra un mensaje con la informacion de rangos donde se encuentra y se pueden 
      realizar acciones en la zona
    * @param Sin parametros.
    * @return No retorna (void)
    */
    public void mostrarRango(){
        System.out.print("[" + profundidadMin + ", " + profundidadMax + "]");
    }
    /*
    * Metodo abstracto para que cada subclase de zona defina su propia presion.
    * @param d: float - Profundidad normalizada
    * @return float: presion correspondiente a cada zona
    */
    public abstract float getPresion(float d);
    /*
    * Metodo para calcular la profundidad normalizada de cada zona, con la formula que se nos dio.
    * @param z: int - Profundidad actual del jugador
    * @return float: profundidad normalizada en el punto z.
    */
    public float profundidadNormalizada(int z){
        float d = z - profundidadMin;
        if ((profundidadMax - profundidadMin) > 1){
            return d/(profundidadMax - profundidadMin);
        }
        return Math.abs(d);
    }
    /*
    * Metodo abstracto para que cada subclase defina como se entra en cada zona.
    * @param jugador: Jugador 
    * @return No retorna (void)
    */
    public abstract void entrar(Jugador jugador);
    /*
    * Metodo abstracto para que cada subclase defina como se explora en cada zona y maneje
      sus propias probabilidades de obtener sus items unicos.
    * @param jugador: Jugador
    * @return No retorna (void)
    */
    public abstract void explorar(Jugador jugador);
    /*
    * Este metodo realiza un calculo para la cantidad de items que el usuario podria integrar a
      su inventario, interactua con este para saber que item guardar y en caso de recibir una 
      entrada invalida termina la ejecucion sin agregar ningun item al inventario y mostrando un
      mensaje de error.
    * @param entrada: Scanner - Acciones del jugador a traves de terminal
             jugador: Jugador
    * @return no retorna (void)
    */
    public void recolectar(Scanner entrada, Jugador jugador){
        float d = this.profundidadNormalizada(jugador.getProfundidadActual());
        int unidades = Math.round(this.nmin + (this.nmax - this.nmin)*d);
        int i = 0;
        int umbral = this.getRecursos().size();
        EnumSet<ItemTipo> lista = this.getRecursos();
        if (unidades > 1){
            System.out.println("selecciona un recurso para obtener " + unidades + " unidades.");
            for (ItemTipo item : lista){
                System.out.println(i+1 + ") " + item);
                i++;
            }
            i = 0;
            String accion = entrada.nextLine();
            try {
                int Accion = Integer.parseInt(accion);
                if (Accion <= umbral && Accion >= 0){
                    for (ItemTipo item : lista){
                        if (i == (Accion-1)){
                            jugador.sumarAItem(item, unidades);
                        }
                        i++;
                    }
                } else {
                    System.out.println("Error: elegiste una opcion inválida :c");
                }
            }
            catch(NumberFormatException e){
                System.out.println("Error: elegiste una opcion inválida :c");
            } 
        } else {
            System.out.println("selecciona un recurso para recolectar " + 1 + " unidad.");
            for (ItemTipo item : lista){
                System.out.println(i+1 + ") " + item);
                i++;
            }
            System.out.print("> ");
            String accion = entrada.nextLine();
            try {
                i = 0;
                int Accion = Integer.parseInt(accion);
                if (Accion <= umbral && Accion >= 0){
                    for (ItemTipo item : lista){
                        if (i == (Accion-1)){
                            jugador.sumarAItem(item, 1);
                        }
                        i++;
                    }
                    jugador.recolectarEfectos();
                } else {
                    System.out.println("Error: elegiste una opcion inválida :c");
                }
            }
            catch(NumberFormatException e){
                System.out.println("Error: elegiste una opcion inválida :c");
            } 
        }
    }
}
