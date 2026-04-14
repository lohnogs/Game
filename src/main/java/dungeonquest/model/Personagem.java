package main.java.dungeonquest.model;

public abstract class Personagem {
    public String nome;
    public int vida;
    public int ataque;
    public int defesa;

    public void receberDano(int dano) {
        int danoFinal = dano - defesa;
        if (danoFinal > 0) {
            vida -= danoFinal;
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
