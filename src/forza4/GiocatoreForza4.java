package forza4;


public interface GiocatoreForza4{

    /** 
     * pretende: partita non null
     * promette: una colonna valida in cui far cadere il disco, senza modificare la partita.
     * lancia IllegalArgumentException se non ci sono colonne valide
     */

    int scegli(Forza4 partita);
}