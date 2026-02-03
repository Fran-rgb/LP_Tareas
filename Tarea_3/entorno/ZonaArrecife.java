package entorno;

import java.util.EnumSet;
import java.util.Random;

import objetos.ItemTipo;
import player.Jugador;

public class ZonaArrecife extends Zona {
    private int piezasTanque;
    /*
    * Este constructor pertencece al objeto ZonaArrecife, que funcionara como una Zona a la que
      podra acceder el jugador, se encarga de inicializar las variables propias de este objeto y se 
      apoya del constructor de la super clase Zona.
    * @param Sin parametros.
    * @return Sin retorno (constructor)
    */
    public ZonaArrecife(){
        super("Zona Arrecife", 0, 199, EnumSet.of(ItemTipo.CUARZO, ItemTipo.SILICIO, ItemTipo.COBRE));
        piezasTanque = 0;
        this.nmin = 1;
        this.nmax = 3;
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
      de que no, se entra a ZonaArrecife y se muestra un mensaje para informarlo, además tambien
      se actualiza la zona anterior para futuras consultas.
    * @param jugador: Jugador
    * @return No retorna (void)
    */
    @Override
    public void entrar(Jugador jugador){
        if (jugador.getZonaAnterior() != this){
            System.out.println("entraste a Zona Arrecife");
            jugador.setZonaActual(this);
            jugador.setZonaAnterior(this);
        }
    }
    /*
    * Este metodo utiliza una variable random para simular la probabilidad de encontrar Piezas Tanque
      propias de esta zona, que en caso de encontrarse se añade al inventario un maximo de 3 veces y
      luego no volvera a aparecer. En caso de no encontrarse realiza un calculo para agregar uno o mas
      items aleatorios de los propios de esta zona al inventario.
    * @param jugador: Jugador
    * @return no retorna (void)
    */
    @Override
    public void explorar(Jugador jugador){
        float d = this.profundidadNormalizada(jugador.getProfundidadActual());
        Random random = new Random();
        int umbral = random.nextInt(100)+1;
        if (umbral <= 30 && piezasTanque <= 3){
            jugador.sumarAItem(ItemTipo.PIEZA_TANQUE, 1);
            piezasTanque++;
        } else {
            if (piezasTanque == 3){
                System.out.println("Ya encontraste todas las PIEZA_TANQUE disponibles.");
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
                    if (i == indice){
                        jugador.sumarAItem(item, 1);
                    }
                    i++;
                }
            }
        }
    }
}
