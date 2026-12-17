package forza4;

public interface SpettatoreForza4 {
    
    /**
     * pretende: disco non null, riga e colonna valide sulla griglia
     * promette: il disco che è stato giocato in quella casella
     */
    void discoGiocato(Disco disco, int riga, int colonna);
}
