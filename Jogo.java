import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Jogo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Bem-vindo ao Jogo!");

        // 4) Escolha do nome do jogador
        System.out.print("Digite o nome do seu personagem: ");
        String nomeJogador = sc.nextLine();

        // 4) Escolha de armas
        System.out.println("\nEscolha sua arma de curta distância:");
        System.out.println("1) Faca (Dano: 40, Chance: 100%)");
        System.out.println("2) Espada (Dano: 90, Chance: 100%)");
        int escolhaCurta = sc.nextInt();
        Arma armaCurta;
        if (escolhaCurta == 1) {
            armaCurta = new Faca();
        } else {
            armaCurta = new Espada();
        }

        System.out.println("\nEscolha sua arma de longa distância:");
        System.out.println("1) Arco e Flecha (Dano: 110, Chance: 40%, Munição: 5)");
        System.out.println("2) Pistola (Dano: 150, Chance: 50%, Munição: 7)");
        int escolhaLonga = sc.nextInt();
        Arma armaLonga;
        if (escolhaLonga == 1) {
            armaLonga = new ArcoEFlecha();
        } else {
            armaLonga = new Pistola();
        }

        Jogador jogador = new Jogador(nomeJogador, 1000);
        jogador.adicionarArma(armaCurta);
        jogador.adicionarArma(armaLonga);

        // 1) Criação dos inimigos
        List<Inimigo> inimigos = new ArrayList<>();
        inimigos.add(new Goblin());
        inimigos.add(new Orc());
        inimigos.add(new Dragao());

        List<String> resultadosBatalhas = new ArrayList<>();

        System.out.println("\nQue a aventura comece, " + jogador.getNome() + "!");

        for (int i = 0; i < inimigos.size(); i++) {
            Inimigo inimigoAtual = inimigos.get(i);
            System.out.println("\n----------------------------------------");
            System.out.println("Você está prestes a enfrentar: " + inimigoAtual.getNome());
            System.out.println("----------------------------------------");

            Batalha batalha = new Batalha(jogador, inimigoAtual);
            batalha.iniciarBatalha();

            resultadosBatalhas.add("Batalha " + (i + 1) + ": " + jogador.getNome() + " vs. " + inimigoAtual.getNome() + " - Vencedor: " + batalha.getVencedor());

            if (jogador.estaVivo()) {
                System.out.println("Você venceu " + inimigoAtual.getNome() + "! Sua vida será restaurada.");
                jogador.restaurarVida();
                jogador.mostraVida();
            } else {
                System.out.println("Game Over! Você foi derrotado por " + inimigoAtual.getNome() + ".");
                break;
            }
        }

        System.out.println("\n===== Resultados Finais das Batalhas ======");
        for (String resultado : resultadosBatalhas) {
            System.out.println(resultado);
        }

        sc.close();
    }
}
