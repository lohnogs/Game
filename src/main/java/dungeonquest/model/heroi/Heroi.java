package main.java.dungeonquest.model.heroi;

import main.java.dungeonquest.model.Personagem;
import java.util.Random;

public class Heroi extends Personagem {
    private int pocoes;
    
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
    
    public void usarPocao() {
        setPocoes(getPocoes() - 1);
        vida += 20;
    }

    @Override
    public void defender() {
        // Implementação padrão para heróis, pode ser sobrescrita pelas subclasses
        System.out.println("Herói tenta se defender!");
        this.defesa += 2; // Aumento temporário de defesa
    }

    public int getPocoes() {
        return pocoes;
    }

    public void setPocoes(int pocoes) {
        this.pocoes = pocoes;
    }
}
