package entorno;

import java.util.EnumSet;
import java.util.Random;

import objetos.ItemTipo;
import player.Jugador;

public class ZonaVolcanica extends Zona{
    private boolean planoEncontrado;

    /*
    * Este constructor pertencece al objeto ZonaVolcanica, que funcionara como una Zona a la que
      podra acceder el jugador, se encarga de inicializar las variables propias de este objeto y se 
      apoya del constructor de la super clase Zona.
    * @param Sin parametros.
    * @return Sin retorno (constructor)
    */
    public ZonaVolcanica(){
        super("Zona Volcanica", 1000, 1500, EnumSet.of(ItemTipo.TITANIO, ItemTipo.SULFURO, ItemTipo.URANIO, ItemTipo.PLANO_NAVE));
        planoEncontrado = false;
        this.nmin = 3;
        this.nmax = 8;
    }
    /*
    * Este metodo retorna la presion de esta zona.
    * @param d: float 
    * @return float: presion infinita en esta zona.
    */
    @Override
    public float getPresion(float d){
        //represente el infinito con un numero muy grande
        return 999999999;
    }
    /*
    * Este metodo verifica si la zona mas reciente donde estuvo el jugador es esta zona. En caso
      de que no, se entra a ZonaVolcanica y se muestra un mensaje para informarlo, además tambien
      se actualiza la zona anterior para futuras consultas.
    * @param jugador: Jugador
    * @return No retorna (void)
    */
    @Override
    public void entrar(Jugador jugador){
        if (jugador.getZonaAnterior() != this){
            System.out.println("entraste a Zona Volcanica");
            jugador.setZonaActual(this);
            jugador.setZonaAnterior(this);
        }
    }
    /*
    * Este metodo utiliza una variable random para simular la probabilidad de encontrar PLANO_NAVE
      propio de esta zona, que en caso de encontrarse se añade al inventario y no vuelve a aparecer.
      En caso de no encontrarse se realiza un calculo para agregar uno o mas items aleatorios de los
      propios de esta zona al inventario.
    * @param jugador: Jugador
    * @return no retorna (void)
    */
    @Override
    public void explorar(Jugador jugador){
        float d = this.profundidadNormalizada(jugador.getProfundidadActual());
        Random random = new Random();
        int umbral = random.nextInt(100)+1;
        if (umbral <= 15 && !planoEncontrado){
            jugador.sumarAItem(ItemTipo.PLANO_NAVE, 1);
            planoEncontrado = true;
            jugador.setTienePlanos(planoEncontrado);
        } else {
            if (planoEncontrado){
                System.out.println("Ya no encontraras otro PLANO_NAVE.");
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
