import java.util.Random;

public class BloqueioEsquiva extends Defesa {
    private int reducaoBloqueio;
    private int chanceEsquiva;

    public BloqueioEsquiva(int reducaoBloqueio, int chanceEsquiva) {
        this.reducaoBloqueio = reducaoBloqueio;
        if (chanceEsquiva < 0) { chanceEsquiva = 0; }
        if (chanceEsquiva > 100) { chanceEsquiva = 100; }
        this.chanceEsquiva = chanceEsquiva;
    }

    @Override
    public int danoReduzido(int danoOriginal) {
        Random rd = new Random();
        int sorteio = rd.nextInt(100);

        if (sorteio < chanceEsquiva) {
            System.out.println("Inimigo esquivou do ataque!");
            return 0; // Esquiva total
        } else {
            System.out.println("Inimigo bloqueou parte do ataque!");
            int danoBloqueado = Math.min(reducaoBloqueio, danoOriginal);
            return danoOriginal - danoBloqueado; // Bloqueio parcial
        }
    }
}
