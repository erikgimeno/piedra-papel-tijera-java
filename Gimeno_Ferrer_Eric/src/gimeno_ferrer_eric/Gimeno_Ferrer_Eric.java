package gimeno_ferrer_eric;

/**
 *
 * @author gimferer
 *
 * Programa de piedra papel o tijera.
 *
 */
import java.util.Scanner;
import java.util.Random;

public class Gimeno_Ferrer_Eric {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        System.out.println("*************************************");
        System.out.println("        Piedra, papel o tijera       ");
        System.out.println("*************************************");
        System.out.print("¿Como te llamas? ");
        String nombre = sc.nextLine().trim(); //Guardamos el nombre eliminando los espacios anteriores y posteriores. 

        if (!nombre.isBlank()) { //Si el nombre no está vacío...
            nombre = nombre.substring(0, 1).toUpperCase() //Primera letra mayúscula
                    + nombre.substring(1).toLowerCase(); //Resto de letras minúscula
        }

        //Creación de variables
        String otraPartida = "";
        int n = 0;
        int resultado = 0;
        int resultadoMaquina = 0;
        String eleccionInicial = "";
        int eleccionFinal = 0;
        int numeroMaquina;
        int partidasJugadas = 0;
        int ganadas = 0;
        int ganadasMaquina = 0;
        int rondasEmpates = 0;

        //Si el usuario no introduce su nombre, fin de la partida. 
        if (nombre.isBlank()) {
            System.out.println("Fin de la partida.");
        } else {

            do {
                //Para reiniciar la puntuación de cada partida. 
                resultado = 0;
                resultadoMaquina = 0;

                do {
                    System.out.print("¿Al mejor de cuantas rondas? (impar, 1-9): ");
                    n = sc.nextInt();

                    if ((n % 2 == 0) || n < 1 || n > 9) {
                        System.out.println("Error. Debe ser un nº impar entre 1 y 9");
                    }

                } while ((n % 2 == 0) || n < 1 || n > 9);

                sc.nextLine(); // Limpiar buffer (preguntado a la IA, no sabía cómo hacer que me funcionara)
                
                //Para que sea al mejor de N, sin necesidad de hacer todas las rondas:
                int victoriasNecesarias = n / 2 + 1;
                for (int i = 1; i <= n && resultado < victoriasNecesarias 
                        && resultadoMaquina < victoriasNecesarias; i++) {

                    System.out.println("Ronda " + i + " [" + nombre + " "
                            + resultado + " - "
                            + resultadoMaquina + " Maquina]");

                    System.out.print("1) Piedra 2) Papel 3) Tijera > ");
                    eleccionInicial = sc.nextLine().toLowerCase();

                    //Convertir entrada del usuario a valor numérico: 
                    switch (eleccionInicial) {

                        case "piedra":
                        case "1":
                            eleccionFinal = 1;
                            break;

                        case "papel":
                        case "2":
                            eleccionFinal = 2;
                            break;

                        case "tijera":
                        case "3":
                            eleccionFinal = 3;
                            break;

                        default:
                            System.out.println("Jugada no valida. Repite.");
                            i--; //Para que no sume una ronda
                            continue; //Para pasar a la siguiente iteración
                    }

                    //Convierte la elección numérica a texto, para que al imprimir 
                    //siempre salga en formato de texto: 
                    String jugadaJugador = "";

                    switch (eleccionFinal) {
                        case 1:
                            jugadaJugador = "piedra";
                            break;
                        case 2:
                            jugadaJugador = "papel";
                            break;
                        case 3:
                            jugadaJugador = "tijera";
                            break;
                    }

                    numeroMaquina = r.nextInt(1, 4); //Numero aleatorio de la máquina

                    String jugadaMaquina = "";
                    //Convierte el número de la máquina a texto
                    switch (numeroMaquina) {

                        case 1:
                            jugadaMaquina = "piedra";
                            break;

                        case 2:
                            jugadaMaquina = "papel";
                            break;

                        case 3:
                            jugadaMaquina = "tijera";
                            break;
                    }

                    System.out.println("Tu: " + jugadaJugador
                            + " | Maquina: " + jugadaMaquina);

                    //Comprobar si gana jugador: 
                    if (((numeroMaquina == 1) && (eleccionFinal == 2))
                            || ((numeroMaquina == 2) && (eleccionFinal == 3))
                            || ((numeroMaquina == 3) && (eleccionFinal == 1))) {

                        resultado++;
                        System.out.println("¡Ganas la ronda!");

                        //Comprobar si gana la máquina: 
                    } else if (((numeroMaquina == 1) && (eleccionFinal == 3))
                            || ((numeroMaquina == 2) && (eleccionFinal == 1))
                            || ((numeroMaquina == 3) && (eleccionFinal == 2))) {

                        resultadoMaquina++;
                        System.out.println("Gana la maquina");

                    } else {

                        rondasEmpates++; //Si no gana ni jugado ni máquina, es empate
                        System.out.println("Empate");
                    }
                }

                //Contador partidas ganadas por jugador:
                if (resultado > resultadoMaquina) {

                    ganadas++;
                    System.out.println(nombre + " gana la partida.");
                    //Contador partidas ganadas por máquina: 
                } else if (resultado < resultadoMaquina) {

                    ganadasMaquina++;
                    System.out.println("La maquina gana la partida.");

                } else { //Si hay empate no aumenta ningun contador: 

                    System.out.println("La partida termina en empate.");
                }

                partidasJugadas++;
                
                
                //Bucle para validar la respuesta del usuario (solo puede ser s o n): 
                do {
                    System.out.print("¿Otra partida? (S/N): ");
                    otraPartida = sc.nextLine().toLowerCase(); 
                    
                    if (!otraPartida.equals("s") && !otraPartida.equals("n")) {
                        System.out.println("Error. Debes introducir S o N."); 
                    }
                } while (!otraPartida.equals("s") && !otraPartida.equals("n")); 
                
                

            } while (otraPartida.equals("s"));

            System.out.println("*************************************");
            System.out.println("             ESTADÍSTICAS            ");
            System.out.println("*************************************");
            System.out.println("    Partidas jugadas: " + partidasJugadas);
            System.out.println("    Ganadas por " + nombre + ": " + ganadas);
            System.out.println("    Ganadas por la maquina: " + ganadasMaquina);
            System.out.println("    Empates de ronda: " + rondasEmpates);

            System.out.println("GRACIAS POR JUGAR CONMIGO!!");

        }

    }

}
