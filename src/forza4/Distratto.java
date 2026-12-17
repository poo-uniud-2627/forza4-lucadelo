package forza4;

import java.util.Random;

public class Distratto implements GiocatoreForza4 {

    private final GiocatoreForza4 strategia;
    private final Random rand = new Random();

    public Distratto(GiocatoreForza4 strategia) {
        if (strategia == null) {
            throw new IllegalArgumentException("strategia non può essere null");
        }
        this.strategia = strategia;
    }

    @Override
    public int scegli(Forza4 partita) {
        if (rand.nextInt(5) == 0) {
            int[] valide = new int[7];
            int count = 0;
            for (int c = 0; c < 7; c++) {
                if (partita.isValida(c)) {
                    valide[count++] = c;
                }
            }
            if (count == 0) {
                throw new IllegalStateException("nessuna colonna valida");
            }
            return valide[rand.nextInt(count)];
        }
        return strategia.scegli(partita);
    }
}
