/*Pequeño juego de cartas
Clases: Carta con palo y valor
Clase: Mazo con lista de cartas.
Método barajar() y repartir().
dos jugadores, que guarde el resultado en un archivo de texto

Clases, objetos y encapsulación.
Constructores y métodos sobrecargados.
Arrays, matrices y colecciones básicas. */

import package01.Carta;
import package01.Mazo;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        Carta carta = new Carta();

        Mazo mazo = new Mazo(carta, 4);
        mazo.barajar();
        mazo.repartir();
    }
}
