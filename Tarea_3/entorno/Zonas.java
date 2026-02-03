package entorno;

public class Zonas {
    private Zona ZonaA;
    private Zona ZonaP;
    private Zona ZonaV;
    private Zona NaveE;

    /*
    * Constructor del objeto Zonas, Inicializa cada Zona que existira durante el desarrollo del juego.
    * @param No recibe parametros.
    * @return No retorna (constructor)
    */
    public Zonas(){
        ZonaA = new ZonaArrecife();
        ZonaP = new ZonaProfunda();
        ZonaV = new ZonaVolcanica();
        NaveE = new NaveEstrellada();
    }
    /*
    * Metodo para obtener ZonaArrecife.
    * @param Sin parametros.
    * @return Zona: ZonaArrecife.
    */
    public Zona getZonaArrecife(){
        return ZonaA;
    }
    /*
    * Metodo para obtener ZonaProfunda.
    * @param Sin parametros.
    * @return Zona: ZonaProfunda.
    */
    public Zona getZonaProfunda(){
        return ZonaP;
    }
    /*
    * Metodo para obtener ZonaVolcanica.
    * @param Sin parametros.
    * @return Zona: ZonaVolcanica.
    */
    public Zona getZonaVolcanica(){
        return ZonaV;
    }
    /*
    * Metodo para obtener NaveEstrellada.
    * @param Sin parametros.
    * @return Zona: NaveEstrellada.
    */
    public Zona getNaveEstrellada(){
        return NaveE;
    }
}
