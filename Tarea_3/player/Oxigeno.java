package player;

public class Oxigeno {
    private int OxigenoRestante;
    private int CapacidadMaxima;
    /*
    * Constructor del objeto Oxigeno, inicializa sus parametros.
    * @param No recibe parametros.
    * @return No retorna (constructor)
    */
    public Oxigeno(){
        this.OxigenoRestante = 60;
        this.CapacidadMaxima = 60;
    }
    /*
    * Metodo que retorna el oxigeno restante.
    * @param No recibe parametros.
    * @return int: oxigeno restante.
    */
    public int getOxigenoRestante(){
        return OxigenoRestante;
    }
    /*
    * Metodo que aumenta la capacidad maxima de oxigeno en un numero recibido.
    * @param masCapacidad: int - capacidad extra para la maxima.
    * @return No retorna (void)
    */
    public void sumaACapacidadMaxima(int masCapacidad){
        CapacidadMaxima += masCapacidad;
    }
    /*
    * Metodo que calcula el coste de oxigeno al moverse y retorna un valor entero redondeado.
    * @param d: float - profundidad normalizada de acuerdo a la zona actual.
             z: int - Profundidad actual.
    * @return int: coste de oxigeno calculado.
    */
    public int Cmover(float d, int z){
        float costo =(3 + 3*d)*z/50; 
        return Math.round(costo);
    }
    /*
    * Metodo que calcula el coste de oxigeno al explorar y retorna un valor entero redondeado.
    * @param d: float - profundidad normalizada de acuerdo a la zona actual.
             z: int - Profundidad actual.
    * @return int: coste de oxigeno calculado.
    */
    public int Cexplorar(float d, float presion){
        float costo = 12 + 10*d + presion;
        return Math.round(costo);
    }
    /*
    * Metodo que calcula el coste de oxigeno al recolectar y retorna un valor entero redondeado.
    * @param d: float - profundidad normalizada de acuerdo a la zona actual.
             z: int - Profundidad actual.
    * @return int: coste de oxigeno calculado.
    */
    public int Crecolectar(float d, float presion){
        float costo = 10 + 6*d + presion; 
        return Math.round(costo);
    }
    /*
    * Metodo que hace un descuento de un valor dado al oxigeno restante, simulando un consumo de este.
    * @param unidades: int - cantidad a descontar.
    * @return No retorna (void)
    */
    public void consumir02(int unidades){
        OxigenoRestante -= unidades; 
    }
    /*
    * Metodo que llena el oxigeno restante a su maxima capacidad.
    * @param No recibe parametros.
    * @return No retorna (void)
    */
    public void recargarCompleto(){
        OxigenoRestante = CapacidadMaxima;
    }
}
