// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import java.util.Scanner;

/**
 * la persona è ROSSO e comincia;
 * 
 * all'inizio la persona sceglie contro quale computer giocare, fra almeno due computer (ad esempio: uno sceglie la prima colonna valida da sinistra, un altro una colonna valida a caso);
 * 
 * dopo ogni mossa si vede la griglia;
 * 
 * alla fine si vede la cronaca della partita: una riga per ogni disco giocato, con il colore e la colonna.
 */

public class Forza4ControComputer {
    private static final int RIGHE = 6;
    private static final int COLONNE = 7;

    public static void main(String[] args) {
        Forza4 partita = new Forza4();
        Scanner tastiera = new Scanner(System.in);

        GiocatoreForza4 computer = scegliComputer(tastiera);
        GiocatoreForza4 persona = new Tastiera(tastiera);

        Cronaca cronaca = new Cronaca();
        partita.aggiungiSpettatore(cronaca);

        while (!partita.isFinita()) {
            stampa(partita);
            Disco turno = partita.getTurno();
            int colonna;

            if (turno == Disco.ROSSO) {
                while (true) {
                    try {
                        colonna = persona.scegli(partita);
                        break;
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage() + ": riprova.");
                    }
                }
            } else {
                colonna = computer.scegli(partita);
                System.out.println("Il computer gioca nella colonna " + colonna + ".");
            }

            partita.gioca(colonna);
        }

        stampa(partita);
        System.out.println(partita.getVincitore() == null ? "Pari." : "Ha vinto " + partita.getVincitore() + ".");

        System.out.println("\nCronaca:");
        for (String riga : cronaca.getEventi()) {
            System.out.println(riga);
        }
    }

    private static GiocatoreForza4 scegliComputer(Scanner tastiera) {
        System.out.println("Scegli il computer: 1 = prima valida, 2 = a caso, 3 = distratto");
        int scelta = tastiera.nextInt();
        if (scelta == 1) {
            return new PrimaValida();
        }
        if (scelta == 2) {
            return new ACaso();
        }
        System.out.println("Strategia base del distratto: 1 = prima valida, 2 = a caso");
        int base = tastiera.nextInt();
        GiocatoreForza4 strategiaBase = (base == 2) ? new ACaso() : new PrimaValida();
        return new Distratto(strategiaBase);
    }

    /** La griglia, con la riga in alto per prima (la riga 0 è quella in basso). */
    private static void stampa(Forza4 partita) {
        System.out.println();
        for (int r = RIGHE - 1; r >= 0; r--) {
            StringBuilder riga = new StringBuilder("|");
            for (int c = 0; c < COLONNE; c++) {
                Disco d = partita.get(r, c);
                riga.append(d == null ? " . " : d == Disco.ROSSO ? " R " : " G ");
            }
            System.out.println(riga.append("|"));
        }
        System.out.println("  0  1  2  3  4  5  6");
    }
}
