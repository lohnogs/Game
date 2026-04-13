package main.java.dungeonquest.model.heroi;

import main.java.dungeonquest.model.Personagem;

public class Guerreiro extends Heroi{
    public Guerreiro() {
        this.defesa = 2; // Baixa defesa para balanceamento
        this.ataque = 20; // Alto ataque para estilo agressivo
    }

    @Override
    public void atacar(Personagem alvo) {
        System.out.println("Guerreiro invoca dois machados!");
        // Dois machados causam dano instantâneo
        alvo.receberDano(this.ataque);
        alvo.receberDano(this.ataque);
    }

    @Override
    public void defender() {
        System.out.println("Guerreiro levanta suas espadas em defesa!");
        this.defesa += 5;
    }
}
