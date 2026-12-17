package forza4;

import java.util.ArrayList;
import java.util.List;

public class Cronaca implements SpettatoreForza4 {

    private final List<String> eventi = new ArrayList<>();

    @Override
    public void discoGiocato(Disco disco, int riga, int colonna) {
        eventi.add(disco + ": colonna " + colonna + ", riga " + riga);
    }

    /**
     * pretende: niente
     * promette: una copia non modificabile della cronaca registrata finora.
     */
    public List<String> getEventi() {
        return List.copyOf(eventi);
    }
}
