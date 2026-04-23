public class Batalha {
    private Criatura jogador;
    private Criatura inimigo;
    private String vencedor;

    public Batalha(Criatura jogador, Criatura inimigo) {
        this.jogador = jogador;
        this.inimigo = inimigo;
    }

    public void iniciarBatalha() {
        System.out.println("\nA BATALHA COMEÇA!");
        System.out.println("################\n");

        jogador.fraseDeApresentacao();
        inimigo.fraseDeApresentacao();

        while (true) {
            System.out.println("\nVez do Jogador: ");
            jogador.fazAtaque(inimigo);

            if (!inimigo.estaVivo()) {
                inimigo.fraseDeMorte();
                System.out.println("Jogador Venceu a batalha contra " + inimigo.getNome() + "!\n");
                this.vencedor = jogador.getNome();
                break;
            }

            System.out.println("Vez do Inimigo: ");
            inimigo.fazAtaque(jogador);

            if (!jogador.estaVivo()) {
                jogador.fraseDeMorte();
                System.out.println("Inimigo " + inimigo.getNome() + " Venceu a batalha!\n");
                this.vencedor = inimigo.getNome();
                break;
            } else {
                jogador.mostraVida();
                inimigo.mostraVida();
            }
        }
    }

    public String getVencedor() {
        return vencedor;
    }
}
