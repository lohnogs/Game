package main.java.dungeonquest.model;

import java.util.Random;

public abstract class Personagem {
    public String nome;
    public int vida;
    public int ataque;
    public int defesa;

    public void receberDano(int dano) {
        Random rand = new Random();
        int roll = rand.nextInt(6) + 1; // Rola um dado de 6 faces (1 a 6)
        if (roll > 3) {
            // Defesa bem-sucedida
            int danoFinal = dano - defesa;
            if (danoFinal > 0) {
                vida -= danoFinal;
                if (vida < 0) {
                    vida = 0;
                }
            }
        } else {
            // Defesa mal-sucedida
            System.out.println("Defesa mal sucedida! Tomando dano completo.");
            vida -= dano;
            if (vida < 0) {
                vida = 0;
            }
        }
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public void exibirStatus() {
        System.out.println(nome + " - Vida: " + vida + ", Ataque: " + ataque + ", Defesa: " + defesa);
    }

    public abstract void atacar(Personagem alvo);

    public abstract void defender();
}
