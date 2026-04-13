package main.java.dungeonquest.model.heroi;

import main.java.dungeonquest.model.Personagem;

public class Mago extends Heroi{
    public Mago() {
        this.defesa = 10; // Alta defesa para proteção
        this.ataque = 5;  // Baixo ataque, foco em suporte
    }

    @Override
    public void atacar(Personagem aliado) {
        // Como suporte, o ataque pode ser usado para curar ou proteger
        // Por exemplo, cura o alvo se ele estiver ferido
        if (aliado.vida < aliado.vida / 2) { // Exemplo: se vida < 50%
            curarAliado(aliado);
        } else {
            criarEscudo(aliado);
        }
    }

    @Override
    public void usarPocao() {
        super.usarPocao();
        System.out.println("Mago usou poção para se curar.");
    }

    // Método para criar escudo mágico em um alvo (si mesmo ou aliado)
    public void criarEscudo(Personagem aliado) {
        aliado.defesa += 5; // Aumenta defesa temporariamente
        System.out.println("Escudo mágico criado para " + aliado.nome + ". Defesa aumentada em 5.");
    }

    // Método para curar um aliado
    public void curarAliado(Personagem aliado) {
        if (getPocoes() > 0) {
            aliado.vida += 20;
            setPocoes(getPocoes() - 1);
            System.out.println("Mago curou " + aliado.nome + " em 20 pontos de vida. Poções restantes: " + getPocoes());
        } else {
            System.out.println("Mago não tem poções suficientes para curar.");
        }
    }

    @Override
    public void defender() {
        System.out.println("Yennefer cria um escudo mágico ao seu redor!");
        this.defesa += 7;
    }
}
