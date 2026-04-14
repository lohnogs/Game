package main.java.dungeonquest.model.inimigo;

import main.java.dungeonquest.model.Personagem;
import java.util.List;
import java.util.Random;

public class Dragao extends Inimigo{
    @Override
    public void atacar(Personagem alvo) {
        Random rand = new Random();
        int roll = rand.nextInt(6) + 1; // Rola um dado de 6 faces (1 a 6)

        if (roll == 6) {
            // Fogo devastador: todos os heróis morrem
            alvo.vida = 0; // Mata o alvo
            System.out.println("O fogo do Dragão foi devastador! Todos os heróis morreram. Derrota do time!");
        } else {
            alvo.vida -= 10; // Dano fixo para representar o ataque do Dragão
        }
    }
}
