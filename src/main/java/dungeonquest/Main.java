package main.java.dungeonquest;

import main.java.dungeonquest.model.heroi.Guerreiro;
import main.java.dungeonquest.model.heroi.Mago;
import main.java.dungeonquest.ui.GameUI;

public class Main {
    public static void main(String[] args) {
        // Criar heróis
        Guerreiro geralt = new Guerreiro();
        geralt.vida = 100;
        geralt.setPocoes(3);

        Mago yennefer = new Mago();
        yennefer.vida = 80;
        yennefer.setPocoes(5);

        // Iniciar o jogo
        GameUI ui = new GameUI();
        ui.iniciarJogo(geralt, yennefer);
    }
}
