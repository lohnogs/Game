package main.java.dungeonquest.model.inimigo;

import main.java.dungeonquest.model.Personagem;

public class Goblin extends Inimigo{
    @Override
    public void atacar(Personagem alvo) {
        super.atacar(alvo);
    }

    public void atacarEmGrupo(Personagem alvo) {
        System.out.println("Goblin ataca em grupo!");
        // Ataque em grupo causa dano adicional
        alvo.receberDano(this.ataque);
        alvo.receberDano(this.ataque / 2); // Dano adicional menor
    }
}
