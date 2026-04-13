package main.java.dungeonquest.model.inimigo;

import main.java.dungeonquest.model.Personagem;
import java.util.List;
import java.util.Random;

public class Dragao extends Inimigo{
    @Override
    public void atacar(Personagem alvo) {
        // O ataque especial é o lançar fogo, que afeta todos os heróis
        // Este método pode ser chamado separadamente no serviço de batalha
    }

    // Método específico para o ataque de fogo do Dragão
    public void lancarFogo(List<Personagem> herois) {
        Random rand = new Random();
        int roll = rand.nextInt(6) + 1; // Rola um dado de 6 faces (1 a 6)
        
        if (roll == 6) {
            // Fogo devastador: todos os heróis morrem
            for (Personagem heroi : herois) {
                heroi.vida = 0;
            }
            System.out.println("O fogo do Dragão foi devastador! Todos os heróis morreram. Derrota do time!");
        } else {
            // Heróis resistem: vitória
            System.out.println("Os heróis resistiram ao fogo do Dragão! Vitória do time!");
            // Aqui, poderia marcar a batalha como vencida, mas assumimos que o serviço de batalha lida com isso
        }
    }
}
