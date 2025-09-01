/*Pequeño juego de cartas
Clases: Carta con palo y valor
Clase: Mazo con lista de cartas.
Método barajar() y repartir().
dos jugadores, que guarde el resultado en un archivo de texto

Clases, objetos y encapsulación.
Constructores y métodos sobrecargados.
Arrays, matrices y colecciones básicas. */
package package01;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Mazo {
    private List<String> lista = new ArrayList<>();
    private Carta carta;
    private int rand1;
    private int rand2;

    private int cardCount;

    public Mazo(Carta carta, int cardCount) {
        this.carta = carta;
        this.cardCount = cardCount;
    }

    public void barajar() {
        Random rand = new Random();
        cardCount = cardCount * 2;

        for (int i = 0; i < cardCount; i++) {
            this.rand1 = rand.nextInt(3);
            this.rand2 = rand.nextInt(11);
            lista.add(carta.cartas[rand1][rand2]);
        }
    }

    public void repartir() {

        if (lista.isEmpty()) {
            System.out.println("Debes barajar las cartas primero");
            return;
        }

        try (FileWriter fr = new FileWriter("texto.txt", true)) {
            int mitad = cardCount / 2;

            List<String> play1 = lista.subList(0, mitad);
            List<String> play2 = lista.subList(mitad, cardCount);

            for (String list : play1) {
                System.out.println("Cartas del jugador uno " + list);
                fr.write("\nCartas del jugador uno " + list);
            }
            for (String list : play2) {
                System.out.println("Cartas del jugador dos " + list);
                fr.write("\nCartas del jugador dos " + list);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
