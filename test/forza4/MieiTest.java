// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * I vostri test: almeno cinque, scritti da voi PRIMA del codice di Forza4,
 * partendo dal contratto
 * nei commenti di Forza4 (prepara, chiama, controlla).
 *
 * Sopra ogni test, una riga di commento, da sola, che comincia con «// Perché:»
 * e dice quale errore
 * troverebbe nel codice di Forza4. La forma:
 *
 * // Perché: un codice che … farebbe … invece di …
 * 
 * @Test
 *       void unNomeCheDiceIlCaso() {
 *       Forza4 p = new Forza4(); // prepara
 *       … // chiama
 *       assertEquals(…, …); // controlla
 *       }
 *
 *       Non copiate i test di Forza4Test: scrivete i vostri.
 *
 *       Questo file è vostro: i test ufficiali non lo toccano. ConsegnaTest
 *       controlla che qui dentro ci
 *       siano almeno cinque test, ognuno con il suo «Perché:».
 */
class MieiTest {

    /**
     * Un aiuto, se vi serve: gioca le colonne date, una dopo l'altra (comincia
     * ROSSO), in una
     * partita nuova. Per esempio: Forza4 p = giocaTutte(new int[] {0, 0, 1});
     */
    private static Forza4 giocaTutte(int[] colonne) {
        Forza4 p = new Forza4();
        for (int c : colonne) {
            p.gioca(c);
        }
        return p;
    }

    // Perché: un codice che non dà il primo turno a ROSSO sbaglia la regola 1.
    @Test
    void cominciaRosso() {
        Forza4 p = new Forza4();
        assertEquals(Disco.ROSSO, p.getTurno());
    }

    // Perché: i dischi rossi devono essere tanti quanti quelli gialli oppure 1 in più
    @Test
    void dischiRossiTantiQuantiDischiGialliOUnoInPiu() {
        Forza4 p = giocaTutte(new int[] {0, 1, 0, 1, 0, 1});
        int rossi = 0;
        int gialli = 0;
        for(int r = 0; r < 6; r++){
            for(int c = 0; c < 7; c++){
                if(p.get(r, c) == Disco.GIALLO)
                    gialli++;
                else if(p.get(r, c) == Disco.ROSSO)
                    rossi++;
            }
        }
        assertTrue(rossi == gialli || rossi == gialli + 1, "i dischi rossi (" + rossi + ") devono essere uguali o uno in più dei gialli (" + gialli + ")");
    }

    // Perché: non ci devono essere caselle vuote sotto il disco.
    @Test
    void nessunaCasellaVuotaSottoUnDisco() {
        Forza4 p = giocaTutte(new int[] {1, 0, 4, 0, 3, 3});
        for(int r = 0; r < 6; r++){
            for(int c = 0; c < 7; c++){
                if(p.get(r, c) != null && r-1 >= 0){
                    assertNotNull(p.get(r - 1, c), "casella vuota in (" + (r - 1) + "," + c + ") sotto il disco in (" + r + "," + c + ")");
                }
            }
        }
    }

    // Perché: tre dischi dello stesso colore in orizzontale non fanno vincere.
    @Test
    void treDischiInOrizzontaleNonFaVincere() {
        Forza4 p = giocaTutte(new int[] {0, 0, 1, 0, 2});
        assertNull(p.getVincitore());
        assertFalse(p.isFinita());
        assertEquals(Disco.GIALLO, p.getTurno());
    }

    // Perché: tre dischi dello stesso colore in verticale non fanno vincere.
    @Test
    void treDischiInVerticaleNonFaVincere() {
        Forza4 p = giocaTutte(new int[] {0, 1, 0, 1, 0});
        assertNull(p.getVincitore());
        assertFalse(p.isFinita());
        assertEquals(Disco.GIALLO, p.getTurno());
    }

    // Perché: tre dischi dello stesso colore in diagonale non fanno vincere.
    @Test
    void treDischiInDiagonaleNonFaVincere() {
        Forza4 p = giocaTutte(new int[] {0, 1, 1, 2, 3, 2, 2});
        assertNull(p.getVincitore());
        assertFalse(p.isFinita());
        assertEquals(Disco.GIALLO, p.getTurno());
    }
    
}
