package objetos;
import player.Jugador;
import java.util.Scanner;


public class RobotExcavador extends Vehiculo{
    private int capacidadCarga = 1000;

    /*
    * Este metodo retorna la capacidad de carga que tiene el robot.
    * @param No recibe parametros.
    * @return int: capacidad de carga.
    */
    public int getCapacidadCarga() {
        return capacidadCarga;
    }

    /*
    * Este metodo retorna la capacidad de carga que tiene el robot.
    * @param No recibe parametros.
    * @return int: capacidad de carga.
    */
    public void mejorarCapacidad(int porcentaje) {
        this.capacidadCarga += (capacidadCarga * porcentaje) / 100;
    }
    /*
    * Este metodo implementa transferirObjetos de la super clase Vehiculo, no fue implementado.
    * @param jugador: Jugador
             paraNave: boolean - distinguiria en que sentido se quieren transferir items
             entrada: Scanner - leeria las entradas del jugador
    * @return No retorna (void)
    */
    @Override
    public void transferirObjetos(Jugador jugador, boolean paraNave, Scanner entrada){
        System.out.println("transfiriendo objetos");
    }
}
