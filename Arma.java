import java.util.Random;

public abstract class Arma {
    private String nome;
    private int dano;
    private int chance;
    private int municao;
    private boolean usaMunicao;

    public Arma(String nome, int dano, int chance) {
        this.nome = nome;
        this.dano = dano;
        this.chance = chance;
        this.usaMunicao = false;
        this.municao = -1; // -1 indica munição infinita
    }

    public Arma(String nome, int dano, int chance, int municao) {
        this.nome = nome;
        this.dano = dano;
        this.chance = chance;
        this.municao = municao;
        this.usaMunicao = true;
    }

    public void descricao() {
        String descMunicao = usaMunicao ? " - munição: " + municao : " - munição: infinita";
        System.out.println(this.nome +
                " - dano: " + this.dano +
                " - chance: " + this.chance + "%" +
                descMunicao);
    }

    public void acao(Criatura c) {
        if (usaMunicao && municao <= 0) {
            System.out.println("A arma " + nome + " está sem munição! Dano zero.");
            c.tomaDano(0);
            return;
        }

        if (usaMunicao) {
            municao--;
        }

        Random rd = new Random();
        int sorteio = rd.nextInt(100);
        if (sorteio < chance) {
            c.tomaDano(this.dano);
        } else {
            System.out.println("Ataque falhou.");
        }
    }

    public String getNome() {
        return nome;
    }
}
