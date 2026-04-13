package main.java.dungeonquest.model.inimigo;

import main.java.dungeonquest.model.Personagem;

public class Orc extends Inimigo {
    private boolean isBerserker = false;

    @Override
    public void atacar(Personagem alvo) {
        // Verifica se deve entrar em modo berserker
        if (!isBerserker && vida <= 50) {
            isBerserker = true;
            ataque *= 2; // Aumenta dano significativamente
            defesa = Math.max(1, defesa / 2); // Diminui defesa, mas não abaixo de 1
            System.out.println("Orc entra em modo berserker! Ataque aumentado, defesa diminuída.");
        }

        // Lógica de ataque com possibilidade de ataque duplo em berserker
        java.util.Random rand = new java.util.Random();
        int roll = rand.nextInt(6) + 1; // Rola um dado de 6 faces (1 a 6)
        if (roll > 3) {
            // Ataque bem-sucedido
            alvo.receberDano(this.ataque);
            if (isBerserker) {
                alvo.receberDano(this.ataque); // Ataque duplo
            }
        } else {
            // Ataque mal-sucedido
            System.out.println("Ataque mal sucedido!");
            this.ataque -= 1; // Diminui o ataque como consequência
            if (this.ataque < 0) {
                this.ataque = 0;
            }
        }
    }
}
