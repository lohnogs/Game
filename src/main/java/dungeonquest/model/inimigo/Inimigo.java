package main.java.dungeonquest.model.inimigo;

import main.java.dungeonquest.model.Personagem;

import java.util.Random;

public class Inimigo extends Personagem {
    @Override
    public void atacar(Personagem alvo) {
        Random rand = new Random();
        int roll = rand.nextInt(6) + 1; // Rola um dado de 6 faces (1 a 6)
        if (roll > 3) {
            // Ataque bem-sucedido
            alvo.receberDano(this.ataque);
        } else {
            // Ataque mal-sucedido
            System.out.println("Ataque mal sucedido!");
            this.ataque -= 1; // Diminui o ataque como consequência
            if (this.ataque < 0) {
                this.ataque = 0;
            }
        }
    }

    @Override
    public void defender() {
        // Implementação padrão para inimigos
        System.out.println("Inimigo tenta se defender!");
        this.defesa += 1; // Aumento mínimo de defesa
    }
}
