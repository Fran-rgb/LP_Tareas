package objetos;

//Interfaz para definir acceso a profundidades específicas.
public interface AccesoProfundidad {
    /*
    * Verifica si se puede acceder a una profundidad
    * @param requerido: int
    * @return boolean: true si se puede acceder y false en caso contrario.
    */
    boolean puedeAcceder(int requerido);
}
