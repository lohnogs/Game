package main.java.dungeonquest.service;

import main.java.dungeonquest.model.Personagem;
import main.java.dungeonquest.model.heroi.Guerreiro;
import main.java.dungeonquest.model.heroi.Mago;
import main.java.dungeonquest.model.inimigo.Goblin;
import main.java.dungeonquest.model.inimigo.Orc;
import main.java.dungeonquest.model.inimigo.Dragao;
import java.util.ArrayList;
import java.util.List;

public class BatalhaService {

    public List<Personagem> criarInimigos() {
        List<Personagem> inimigos = new ArrayList<>();

        // Criar Goblin
        Goblin goblin = new Goblin();
        goblin.nome = "Goblin";
        goblin.vida = 50;
        goblin.ataque = 10;
        goblin.defesa = 5;
        inimigos.add(goblin);

        // Criar Orc
        Orc orc = new Orc();
        orc.nome = "Orc";
        orc.vida = 80;
        orc.ataque = 15;
        orc.defesa = 8;
        inimigos.add(orc);

        // Criar Dragão
        Dragao dragao = new Dragao();
        dragao.nome = "Dragão";
        dragao.vida = 150;
        dragao.ataque = 25;
        dragao.defesa = 10;
        inimigos.add(dragao);

        return inimigos;
    }

    public void processarAcao(int acao, Personagem heroi, Personagem inimigo) {
        if (acao == 1) {
            heroi.atacar(inimigo);
        } else if (acao == 2) {
            if (heroi instanceof Guerreiro) {
                ((Guerreiro) heroi).defender();
            } else if (heroi instanceof Mago) {
                ((Mago) heroi).defender();
            }
        } else if (acao == 3) {
            System.out.println("Você desistiu da batalha. Saindo do jogo.");
            heroi.vida = 0;
        } else {
            System.out.println("Ação inválida!");
        }
    }

    public void processarTurnoInimigo(Personagem inimigo, Personagem heroi) {
        if (inimigo.estaVivo()) {
            System.out.println("\n--- Turno do " + inimigo.nome + " ---");
            inimigo.atacar(heroi);
        }
    }
}
