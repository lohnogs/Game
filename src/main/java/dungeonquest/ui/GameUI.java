package main.java.dungeonquest.ui;

import main.java.dungeonquest.model.Personagem;
import main.java.dungeonquest.model.heroi.Guerreiro;
import main.java.dungeonquest.model.heroi.Mago;
import main.java.dungeonquest.model.inimigo.Goblin;
import main.java.dungeonquest.model.inimigo.Orc;
import main.java.dungeonquest.model.inimigo.Dragao;
import main.java.dungeonquest.service.BatalhaService;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GameUI {
    private Scanner scanner;
    private Personagem heroi;
    private List<Personagem> inimigos;
    private int indiceInimigoAtual;
    private BatalhaService batalhaService;

    public GameUI() {
        this.scanner = new Scanner(System.in);
        this.inimigos = new ArrayList<>();
        this.batalhaService = new BatalhaService();
    }

    public void iniciarJogo(Guerreiro geralt, Mago yennefer) {
        System.out.println("=== BEM-VINDO AO DUNGEON QUEST ===");
        System.out.println("Escolha seu personagem:");
        System.out.println("1 - Geralt (Guerreiro)");
        System.out.println("2 - Yennefer (Mago)");
        System.out.print("Digite sua escolha: ");

        int escolha = scanner.nextInt();

        if (escolha == 1) {
            this.heroi = geralt;
            heroi.nome = "Geralt";
        } else if (escolha == 2) {
            this.heroi = yennefer;
            heroi.nome = "Yennefer";
        } else {
            System.out.println("Escolha inválida! Saindo do jogo.");
            return;
        }

        System.out.println("Você escolheu " + heroi.nome + "! Começaremos com Goblin!");

        // Criar inimigos
        this.inimigos = batalhaService.criarInimigos();

        // Iniciar batalha
        this.indiceInimigoAtual = 0;
        executarBatalhas();
    }

    private void executarBatalhas() {
        while (indiceInimigoAtual < inimigos.size() && heroi.estaVivo()) {
            Personagem inimigo = inimigos.get(indiceInimigoAtual);
            executarBatalha(heroi, inimigo);

            if (!inimigo.estaVivo()) {
                System.out.println("Vitória! Você derrotou " + inimigo.nome + "!");
                indiceInimigoAtual++;

                if (indiceInimigoAtual < inimigos.size()) {
                    System.out.println("\nPróximo inimigo: " + inimigos.get(indiceInimigoAtual).nome);
                } else {
                    System.out.println("\n=== PARABÉNS! VOCÊ VENCEU O JOGO! ===");
                }
            }
        }

        if (!heroi.estaVivo()) {
            System.out.println("\n=== DERROTA! O " + heroi.nome + " foi derrotado! ===");
        }

        scanner.close();
    }

    private void executarBatalha(Personagem heroi, Personagem inimigo) {
        System.out.println("\n=== BATALHA INICIADA: " + heroi.nome + " vs " + inimigo.nome + " ===\n");

        while (heroi.estaVivo() && inimigo.estaVivo()) {
            // Turno do jogador
            System.out.println("--- Seu Turno ---");
            System.out.println("Vida de " + heroi.nome + ": " + heroi.vida);
            System.out.println("Vida de " + inimigo.nome + ": " + inimigo.vida);
            System.out.println("\nEscolha uma ação:");
            System.out.println("1 - Atacar");
            System.out.println("2 - Defender");
            System.out.println("3 - Desistir");
            System.out.print("Digite sua escolha: ");

            int acao = scanner.nextInt();

            if (acao == 1 || acao == 2 || acao == 3) {
                batalhaService.processarAcao(acao, heroi, inimigo);
                if (acao == 3) return;
            } else {
                System.out.println("Ação inválida!");
                continue;
            }

            // Turno do inimigo
            batalhaService.processarTurnoInimigo(inimigo, heroi);

            System.out.println();
        }
    }
}
