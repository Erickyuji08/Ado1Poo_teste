public class Goblin extends Inimigo {
    public Goblin() {
        super("Goblin", 150, 30);
    }

    @Override
    public void fraseDeApresentacao() {
        System.out.println("Grrr... eu sou o Goblin!");
    }

    @Override
    public void fraseDeMorte() {
        System.out.println("Aaaargh... fui derrotado!");
    }
}
