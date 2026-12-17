package forza4;

public class PrimaValida implements GiocatoreForza4{

    @Override
    public int scegli(Forza4 partita){
        for(int c = 0; c < 7; c++){
            if(partita.isValida(c)) return c;
        }
        throw new IllegalArgumentException("non ci sono colonne libere");
    }
    
}