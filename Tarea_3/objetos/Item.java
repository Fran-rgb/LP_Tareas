package objetos;

/**
 * Representa un ítem en el inventario del jugador o de un vehículo.
 */
public class Item {
    //atributos de Item
    private ItemTipo tipo;
    private int cantidad;

    /*
    * Constructor de objeto Item, asigna los valores recibidos a sus atributos.
    * @param tipo: ItemTipo 
             cantidad: int
    * @return No retorna (constructor)
    */
    public Item(ItemTipo tipo, int cantidad) {
        this.tipo = tipo;
        this.cantidad = cantidad;
    }
    /*
    * Este metodo retorna el tipo de Item.
    * @param No recibe parametros.
    * @return ItemTipo: tipo de Item.
    */
    public ItemTipo getTipo() {
        return tipo;
    }

    /*
    * Este metodo retorna la cantidad de Item.
    * @param No recibe parametros.
    * @return int: cantidad de Item.
    */
    public int getCantidad() {
        return cantidad;
    }
    /*
    * Este metodo cambia el valor de cantidad por una nueva cantidad recibida.
    * @param cantidad: int 
    * @return No retorna (void)
    */
    public void setCantidad(int cantidad){
        this.cantidad = cantidad;
    }
    /*
    * Este metodo recibe un parametro int para sumarlo en el atributo cantidad.
    * @param extra: int - cantidad a sumar.
    * @return No retorna (void)
    */
    public void agregarCantidad(int extra) {
        this.cantidad += extra;
    }
    /*
    * Este metodo reduce el atributo cantidad en un numero dado, en caso de al reducir quedar un
      numero menor a 0, se reemplaza el valor por 0
    * @param reduccion: int - cantidad a reducir
    * @return ItemTipo: tipo de Item.
    */
    public void reducirCantidad(int reduccion) {
        int nuevo = cantidad - reduccion;
        if(nuevo > 0){
            cantidad = nuevo;
        } else {
            cantidad = 0;
        }
    }
    /*
    * Este metodo forma un string con los atributos de Item para poder mostrarse por pantalla.
    * @param No recibe parametros.
    * @return String: Item de forma legible para el usuario.
    */
    @Override
    public String toString() {
        return tipo + " (x" + cantidad + ")";
    }
}
