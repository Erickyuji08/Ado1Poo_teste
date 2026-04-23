public class Dragao extends Inimigo {
    public Dragao() {
        super("Dragão", 800, 150, new BloqueioEsquiva(50, 30)); // 50 de bloqueio, 30% de esquiva
    }

    @Override
    public void fraseDeApresentacao() {
        System.out.println("Eu sou o Dragão, o terror dos céus!");
    }

    @Override
    public void fraseDeMorte() {
        System.out.println("Meu fogo se apagou...");
    }
}
