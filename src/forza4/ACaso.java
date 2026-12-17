package forza4;
import java.util.Random;

public class ACaso implements GiocatoreForza4{

    private Random rand = new Random();

    @Override
    public int scegli(Forza4 partita){
        int[] valide = new int[7];
        int count = 0;
        for (int c = 0; c < 7; c++) {
            if (partita.isValida(c)) 
                valide[count++] = c;
        }
        if (count == 0) {
            throw new IllegalStateException("non ci sono colonne libere");
        }
        return valide[rand.nextInt(count)];
    }
}   