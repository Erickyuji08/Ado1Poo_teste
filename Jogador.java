import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Jogador extends Criatura {
    private List<Arma> armas = new ArrayList<>();
    private int vidaInicial;

    public Jogador(String nome, int vidaInicial) {
        super(nome, vidaInicial);
        this.vidaInicial = vidaInicial;
    }

    public void adicionarArma(Arma arma) {
        this.armas.add(arma);
    }

    public void restaurarVida() {
        this.setVida(vidaInicial);
    }

    @Override
    public void fazAtaque(Criatura criaturaAtacada) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escolha sua arma: ");
        int n = 0;
        for (Arma arma : armas) {
            n++;
            System.out.print(n + ") ");
            arma.descricao();
        }
        int escolha = sc.nextInt();
        while (escolha < 1 || escolha > n) {
            System.out.println("Número inválido, digite novamente:");
            escolha = sc.nextInt();
        }
        armas.get(escolha - 1).acao(criaturaAtacada);
    }

    @Override
    public void fraseDeApresentacao() {
        System.out.println("Não contava com minha astúcia!");
    }

    @Override
    public void fraseDeMorte() {
        System.out.println("Pipipipipipipipipi");
    }
}
