package forza4;

import java.util.Scanner;

public class Tastiera implements GiocatoreForza4 {
    private Scanner tastiera;

    public Tastiera(Scanner scanner) {
        if (scanner == null)
            throw new IllegalArgumentException("Lo scanner nond deve essere null");
        this.tastiera = scanner;
    }

    @Override
    public int scegli(Forza4 partita) {
        System.out.print("Scegliere una colonna valida (tra 0 e 6):");
        if (!tastiera.hasNextInt()) {
            tastiera.next();
            throw new IllegalArgumentException("input non intero");
        }
        
        int colonna = tastiera.nextInt();
        if (!partita.isValida(colonna))
            throw new IllegalArgumentException("colonna non valida");

        return colonna;
    }
}
