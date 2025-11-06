/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetojogoludo;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;

/**
 *
 * @author Usuario
 */
public class Jogadores{
    protected Pecas[] pecas;
    protected Color cor;
    protected Point[] caminho;
    protected int posicaoInicial;

    // Construtor: inicializa o jogador com cor, caminho e posição inicial
    public Jogadores(Color cor, Point[] caminho, int posicaoInicial) {
        this.cor = cor;
        this.caminho = caminho;
        this.posicaoInicial = posicaoInicial;
        this.pecas = new Pecas[4];
    }

    // Retorna o array de peças do jogador
    public Pecas[] getPecas() {
        return pecas;
    }

    // Retorna a cor do jogador
    public Color getCor() {
        return cor;
    }

    // Desenha todas as peças do jogador
    public void desenharPecas(Graphics g) {
        for (Pecas p : pecas) {
            p.desenhar(g);
        }
    }

    // Move uma peça do jogador pelo número de passos sorteado
    public void moverPeca(Pecas peca, int passos, Tabuleiro tabuleiro) {
        peca.mover(passos, tabuleiro);
     }
    
    // Inicializa as peças do jogador nas posições iniciais
    public void inicializarPecas(int[][] posicoesIniciais) {
        for (int i = 0; i < 4; i++) {
            int x = posicoesIniciais[i][0];
            int y = posicoesIniciais[i][1];
            pecas[i] = new Pecas(x, y, cor, caminho, posicaoInicial);
            pecas[i].setDono(this); // Define o dono da peça
        }
    }
}

















