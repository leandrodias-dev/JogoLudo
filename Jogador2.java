/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetojogoludo;
import javax.swing.*;
import java.awt.*;
/**
 *
 * @author Usuario
 */
public class Jogador2 extends Jogadores {
    // Construtor: inicializa Jogador2 com cor magenta, caminho, posição inicial e posições das peças
    public Jogador2(Point[] caminho, int posicaoInicial, int[][] posicoesIniciais) {
        super(Color.MAGENTA, caminho, posicaoInicial);
        inicializarPecas(posicoesIniciais);
    }
    // Método para mover uma peça do Jogador2
    // Polimorfismo: este método sobrescreve o método moverPeca da superclasse Jogadores.
    // Permite que Jogador2 tenha um comportamento próprio ao mover peças, podendo ser tratado como Jogadores.
    @Override
    public void moverPeca(Pecas peca, int passos, Tabuleiro tabuleiro) {
        System.out.println("[Jogador2] moverPeca chamado");
        if (peca != null) {
            peca.mover(passos, tabuleiro);
        }
    }
    // Método para mover uma peça animadamente, passo a passo, com callback ao final
    public void moverAnimado(Pecas peca, int passos, Tabuleiro tabuleiro, Runnable onFinish) {
        if (peca == null) return;
        int pr = passos;
        // Se a peça está inativa e tirou 6, ativa e move o primeiro passo
        if (!peca.estaAtiva() && passos >= 1 && passos == 6) {
            peca.mover(1, tabuleiro);
            pr = passos - 1;
        }
        final int passosRestantes = pr;
        if (passosRestantes <= 0) {
            if (onFinish != null) onFinish.run();
            return;
        }
        // Cria um timer para animar o movimento da peça, 1 passo por vez
        Timer timer = new Timer(250, null);
        final int[] contador = {0};
        timer.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                if (contador[0] < passosRestantes) {
                    peca.mover(1, tabuleiro); // Move 1 passo por vez
                    contador[0]++;
                } else {
                    timer.stop();
                    if (onFinish != null) onFinish.run();
                }
            }
        });
        timer.start();
    }
}
