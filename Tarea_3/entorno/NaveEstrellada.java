package entorno;

import java.util.EnumSet;
import java.util.Random;

import objetos.ItemTipo;
import player.Jugador;

public class NaveEstrellada extends Zona{
    private boolean moduloEncontrado;
    /*
    * Este constructor pertencece al objeto NaveEstrellada, que funcionara como una Zona a la que
      podra acceder el jugador, se encarga de inicializar las variables propias de este objeto y se 
      apoya del constructor de la super clase Zona.
    * @param Sin parametros.
    * @return Sin retorno (constructor)
    */
    public NaveEstrellada(){
        super("Nave Estrellada", 0, 0, EnumSet.of(ItemTipo.CABLES, ItemTipo.PIEZAS_METAL));
        moduloEncontrado = false;
        this.nmin = 1;
        this.nmax = 4;
    }
    /*
    * Este metodo retorna la presion de esta zona.
    * @param d: float 
    * @return float: presion 0 en esta zona.
    */
    @Override
    public float getPresion(float d){
        return 0;
    }
    /*
    * Este metodo verifica si la zona mas reciente donde estuvo el jugador es esta zona. En caso
      de que no, se entra a NaveEstrellada y se muestra un mensaje para informarlo, además tambien
      se actualiza la zona anterior para futuras consultas.
    * @param jugador: Jugador
    * @return No retorna (void)
    */
    @Override
    public void entrar(Jugador jugador){
        if (jugador.getZonaAnterior() != this){
            System.out.println("entraste a Nave Estrellada");
            jugador.setZonaActual(this);
            jugador.setZonaAnterior(this);
        }
    }
    /*
    * Este metodo utiliza una variable random para simular la probabilidad de encontrar el Modulo 
      profundidad propio de esta zona, que en caso de encontrarse se añade al inventario y no 
      volvera a aparecer y en caso de no encontrarse realiza un calculo para agregar uno o mas items
      aleatorios de los propios de esta zona al inventario.
    * @param jugador: Jugador
    * @return no retorna (void)
    */
    @Override
    public void explorar(Jugador jugador){
        float d = this.profundidadNormalizada(jugador.getProfundidadActual());
        Random random = new Random();
        int umbral = random.nextInt(100)+1;
        if (umbral <= 25 && !moduloEncontrado){
            jugador.sumarAItem(ItemTipo.MODULO_PROFUNDIDAD, 1);
            moduloEncontrado = true;
        } else {
            if (moduloEncontrado){
                System.out.println("Ya no encontraras otro MODULO_PROFUNDIDAD.");
            } else {
                System.out.println("No encontraste el item :c");
            }
            EnumSet<ItemTipo> lista = this.getRecursos();
            int indice = random.nextInt(this.getRecursos().size());
            int i = 0;
            if (this.nmin*d > 1){
                int n = Math.round(this.nmin*d);
                for (ItemTipo item : lista){
                    if (i == indice){
                        jugador.sumarAItem(item, n);
                    }
                    i++;
                }
            } else {
                for (ItemTipo item : lista){
                    if (i == umbral){
                        jugador.sumarAItem(item, 1);
                    }
                    i++;
                }
            }
        }
    }
}