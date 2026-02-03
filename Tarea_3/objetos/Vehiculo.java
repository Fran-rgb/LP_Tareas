package objetos;

import java.util.ArrayList;
import java.util.List;
import player.Jugador;
import java.util.Scanner;


public abstract class Vehiculo {
    private List<Item> bodega;

    /*
    * Constructor de la super clase Vehiculo, inicializa la bodega vacia
    * @param No recibe parametros.
    * @return No retorna (constructor)
    */
    public Vehiculo(){
        bodega = new ArrayList<>();
    }

    /*
    * Este metodo abstracto espera ser implementado por las sub clases para definir la 
      transferencia de objetos.
    * @param jugador: Jugador
             paraNave: boolean - distingue en que sentido se quieren transferir items
             entrada: Scanner - lee las entradas del jugador
    * @return No retorna (void)
    */
    public abstract void transferirObjetos(Jugador jugador, boolean paraNave, Scanner entrada);

    /*
    * Este metodo retorna la bodega actual de la nave.
    * @param No recibe parametros.
    * @return List<Item>: lista de Item's que representa la bodega.
    */
    public List<Item> getBodega() {
        return bodega;
    }
    /*
    * Este metodo recibe una lista para cambiar el contenido de la bodega con el contenido de esa
      lista
    * @param bodega: List<Item> - Nueva bodega que reemplaza la original
    * @return No retorna (void)
    */
    public void setBodega(List<Item> bodega){
        this.bodega = bodega;
    }
}
