import player.*;
import java.util.Scanner;


public class Main {
    /*
    * Metodo principal para ejecutar el juego, se encarga de inicializar los objetos que se utilizaran
      en el programa e interactuar con el usuario y realizar llamadas dependiendo de esas interacciones
      para llamar otros metodos y que exista una experiencia de juego.
    * @param args: String[] - argumentos para la ejecucion del programa (en este caso no se usan)
    * @return no retorna (void)
    */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        boolean jugando = true;
        Jugador jugador = new Jugador();
        System.out.println("Bienvenid@ nuevo explorador. Por favor ingresa tu nombre:");
        System.out.print("> ");
        int AccionesEnNaveEstrellada = 0;
        String nombre = entrada.nextLine();
        jugador.setNombre(nombre);
        while(jugando){
            jugador.verEstadoJugador();
            if (jugador.getEnNave()){
                System.out.println("Recursos en la nave: " + jugador.getNave().getBodega());
            }
            System.out.println("¿Que deseas hacer?");
            System.out.println("1) Cambiar nombre del explorador");
            if (jugador.getEnNave()){
                System.out.println("2) Salir de la nave");
                System.out.println("3) Gestionar inventario");
                System.out.println("4) Crear objetos");
                if(jugador.getEnNaveEstrellada()){
                    System.out.println("5) Ir a Zona Arrecife");
                } else {
                    System.out.println("5) Desender");
                    System.out.println("6) Ascender");
                }
            } else {
                System.out.println("2) Entrar a la nave");
                System.out.println("3) Explorar");
                System.out.println("4) Recolectar");
                if(jugador.getEnNaveEstrellada()){
                    System.out.println("5) Ir a Zona Arrecife");
                } else {
                    System.out.println("5) Desender");
                    System.out.println("6) Ascender");
                }
            }
            if (jugador.getProfundidadActual() == 0){
                if (!jugador.getEnNaveEstrellada()){
                    System.out.println("7) Ir a Nave Estrellada");
                } 
            } 
            System.out.println("0) Salir");
            System.out.print("> ");
            String accion = entrada.nextLine();
            try {
                int Accion = Integer.parseInt(accion);
                switch(Accion){
                    case 0:
                        jugando = false;
                        break;
                    case 1:
                        System.out.println("Por favor, ingresa un nuevo nombre:");
                        System.out.print("> ");
                        String nombre2 = entrada.nextLine();
                        jugador.setNombre(nombre2);
                        break;
                    case 2:
                        if (jugador.getEnNave()){
                            jugador.salirNave();
                        } else {
                            jugador.entrarNave();
                        }
                        break;
                    case 3:
                        if (jugador.getEnNave()){
                            System.out.println("1) Extraer objetos");
                            System.out.println("2) Guardar objetos");
                            String desicionString = entrada.nextLine();
                            try{
                                int desicion = Integer.parseInt(desicionString);
                                if(desicion == 1){
                                    jugador.getNave().transferirObjetos(jugador, false, entrada);
                                } else if (desicion == 2){
                                    jugador.getNave().transferirObjetos(jugador, true, entrada);
                                }
                            }
                            catch(NumberFormatException e){
                                System.out.println("Error al elegir opción.");
                                break;
                            }
                        } else {
                            jugador.getZonaActual().explorar(jugador);
                            if (!jugador.getEnNaveEstrellada()){
                                jugador.explorarEfectos();
                                if(jugador.getTanqueOxigeno().getOxigenoRestante() <= 0){
                                    jugador.ProtocoloDeMuerte();
                                }
                            } else {
                                AccionesEnNaveEstrellada ++;
                                if (AccionesEnNaveEstrellada == 1 && !jugador.getTrajeTermico()){
                                    System.out.print("Sientes que el calor te esta afectando, crees que seria mejor salir de aqui por ahora.");
                                }
                                if (AccionesEnNaveEstrellada >= 2 && !jugador.getTrajeTermico()){
                                    jugador.ProtocoloDeMuerte();
                                }
                            }
                        }
                        break;
                    case 4:
                        if (jugador.getEnNave()){
                            jugador.getNave().crearObjetos(entrada, jugador);
                        } else if (jugador.getEnNaveEstrellada()){
                            AccionesEnNaveEstrellada ++;
                            if (AccionesEnNaveEstrellada == 1 && !jugador.getTrajeTermico()){
                                System.out.print("Sientes que el calor te esta afectando, crees que seria mejor salir de aqui por ahora.");
                            }
                            if (AccionesEnNaveEstrellada >= 2 && !jugador.getTrajeTermico()){
                                jugador.ProtocoloDeMuerte();
                            }
                        } else {
                            jugador.getZonaActual().recolectar(entrada, jugador);
                            if(jugador.getTanqueOxigeno().getOxigenoRestante() <= 0){
                                jugador.ProtocoloDeMuerte();
                            }
                        }
                        break;
                    case 5:
                        if (jugador.getEnNaveEstrellada()){
                            jugador.viajeNaveEstrellada();
                        } else {
                            System.out.print("Zona Actual entre ");
                            jugador.getZonaActual().mostrarRango();
                            System.out.println();
                            System.out.println("Cuanto quieres descender?");
                            System.out.print("> ");
                            String metrostringD = entrada.nextLine();
                            try{
                                int metrosD = Integer.parseInt(metrostringD);
                                if (metrosD <= 0){
                                    System.out.println("Por favor, introduzca un número mayor a 0.");
                                    break;
                                }
                                int nuevaProfundidadD = jugador.getProfundidadActual() + metrosD;
                                if(jugador.getEnNave() && jugador.getNave().puedeAcceder(nuevaProfundidadD)){
                                    jugador.descenderNave(metrosD);
                                } else if (jugador.puedeAcceder(nuevaProfundidadD) && !jugador.getEnNave()){
                                    jugador.descender(metrosD);
                                } else {
                                    System.out.println("Descenso invalido.");
                                }
                                if(jugador.getTanqueOxigeno().getOxigenoRestante() <= 0){
                                    jugador.ProtocoloDeMuerte();
                                }
                            }
                            catch(NumberFormatException e){
                                System.out.println("Descenso invalido.");
                            }
                        }
                        break;
                    case 6:
                        if(jugador.getEnNaveEstrellada()){
                            System.out.println("Todo mal, elegiste una opcion inválida");
                        } else {
                            System.out.print("Zona Actual entre ");
                            jugador.getZonaActual().mostrarRango();
                            System.out.println();
                            System.out.println("Cuanto quieres ascender?");
                            System.out.print("> ");
                            String metrostringA = entrada.nextLine();
                            try{
                                int metrosA = Integer.parseInt(metrostringA);
                                if (metrosA <= 0){
                                    System.out.println("Por favor, introduzca un número mayor a 0.");
                                    break;
                                }
                                int nuevaProfundidadD = jugador.getProfundidadActual() - metrosA;
                                if(jugador.getEnNave() && jugador.getNave().puedeAcceder(nuevaProfundidadD)){
                                    jugador.ascenderNave(metrosA);
                                } else if (jugador.puedeAcceder(nuevaProfundidadD)){
                                    jugador.ascender(metrosA);
                                }
                                if(jugador.getTanqueOxigeno().getOxigenoRestante() <= 0){
                                    jugador.ProtocoloDeMuerte();
                                }
                            }
                            catch(NumberFormatException e){
                                System.out.println("Descenso invalido.");
                            }
                        }
                        break;
                    case 7:
                        if(jugador.getEnNaveEstrellada()){
                            System.out.println("Todo mal, elegiste una opcion inválida");
                        } else {
                            jugador.viajeNaveEstrellada();
                        }
                        break;
                    default:
                        System.out.println("Todo mal, elegiste una opcion inválida");
                        break;
                }
            }
            catch(NumberFormatException e){
                System.out.println("Todo mal, elegiste una opcion inválida");
            }
        }
        entrada.close();
    }
}
