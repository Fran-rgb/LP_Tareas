package entorno;

import java.util.EnumSet;
import java.util.Random;

import objetos.ItemTipo;
import player.Jugador;

public class ZonaProfunda extends Zona{
    private int presion;

    /*
    * Este constructor pertencece al objeto ZonaProfunda, que funcionara como una Zona a la que
      podra acceder el jugador, se encarga de inicializar las variables propias de este objeto y se 
      apoya del constructor de la super clase Zona.
    * @param Sin parametros.
    * @return Sin retorno (constructor)
    */
    public ZonaProfunda(){
        super("Zona Profunda", 200, 999, EnumSet.of(ItemTipo.PLATA, ItemTipo.ORO, ItemTipo.ACERO, ItemTipo.DIAMANTE, ItemTipo.MAGNETITA));
        presion = 10;
        this.nmin = 2;
        this.nmax = 6;
    }
    /*
    * Este metodo retorna la presion de esta zona.
    * @param d: float 
    * @return float: presion 0 en esta zona.
    */
    @Override
    public float getPresion(float d){
        return (presion + 6*d);
    }
    /*
    * Este metodo verifica si la zona mas reciente donde estuvo el jugador es esta zona. En caso
      de que no, se entra a ZonaProfunda y se muestra un mensaje para informarlo, además tambien
      se actualiza la zona anterior para futuras consultas.
    * @param jugador: Jugador
    * @return No retorna (void)
    */
    @Override
    public void entrar(Jugador jugador){
        if (jugador.getZonaAnterior() != this){
            System.out.println("entraste a Zona Profunda");
            jugador.setZonaActual(this);
            jugador.setZonaAnterior(this);
        }
    }
    /*
    * Este metodo utiliza una variable random para elegir un item aleatorio de los propios de esta
      zona y realiza un calculo para agregar uno o mas de este item al inventario.
    * @param jugador: Jugador
    * @return no retorna (void)
    */
    @Override
    public void explorar(Jugador jugador){
        float d = this.profundidadNormalizada(jugador.getProfundidadActual());
        EnumSet<ItemTipo> lista = this.getRecursos();
        Random random = new Random();
        int umbral = random.nextInt(this.getRecursos().size());
        int i = 0;
        if (this.nmin*d > 1){
            int n = Math.round(this.nmin*d);
            for (ItemTipo item : lista){
                if (i == umbral){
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
