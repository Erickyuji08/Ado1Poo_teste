import java.util.Random;

public class Orc extends Inimigo {
    public Orc() {
        super("Orc", 300, 70);
    }

    @Override
    public void fraseDeApresentacao() {
        System.out.println("Eu sou o Orc e vou esmagar você!");
    }

    @Override
    public void fraseDeMorte() {
        System.out.println("Minha horda vai vingar-me!");
    }

    @Override
    public void fazAtaque(Criatura criaturaAtacada) {
        Random rd = new Random();
        if (rd.nextInt(100) < 20) { // 20% de chance de não atacar
            System.out.println("Orc hesitou e não atacou desta vez!");
        } else {
            super.fazAtaque(criaturaAtacada);
        }
    }
}
