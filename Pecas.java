/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetojogoludo;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.Timer;
/**
 *
 * @author Usuario
 */

// Classe que representa uma peça do jogo Ludo
    // Responsável por controlar posição, estado, cor, movimentação e animação da peça
public class Pecas implements Movimentacao{
    private int x, y;
    private int posicao = -1;
    private final Color cor;
    private boolean ativa = false;
    private int posicaoInicialJogador;
    private boolean emRetaFinal = false;
    private int posicaoFinal = 0;
    private Point[] caminho;
    private final int baseX;
    private final int baseY;
    private Jogadores dono;
    
    public Pecas(int x, int y, Color cor, Point[] caminho, int posicaoInicialJogador) {
        // Inicializa a peça na base, com cor, caminho e posição inicial do jogador
        this.x = x;
        this.y = y;
        this.baseX = x;
        this.baseY = y;
        this.cor = cor;
        this.caminho = caminho;
        this.posicaoInicialJogador = posicaoInicialJogador;
    }

    // Desenha a peça na tela
    public void desenhar(Graphics g) {
        g.setColor(cor);
        g.fillOval(x, y, 20, 20);
        g.setColor(Color.BLACK);
        g.drawOval(x, y, 20, 20);
    }

    // Verifica se o clique do mouse está dentro da peça
    public boolean contem(int mx, int my) {
        return new Rectangle(x, y, 20, 20).contains(mx, my);
    }

    // Move a peça de acordo com o número de passos e regras do Ludo
    @Override
    public void mover(int passos, Tabuleiro tabuleiro) {
        // Se a peça está na base e tirou 6, ativa e coloca no início do caminho
        if (!ativa && passos == 6) {
            ativa = true;
            posicao = 0;
            int posicaoRelativa = posicaoInicialJogador % caminho.length;
            x = caminho[posicaoRelativa].x;
            y = caminho[posicaoRelativa].y;
            tabuleiro.repaint();
            animarMovimento(tabuleiro);
        } else if (ativa) {
            // Se já está ativa, calcula a posição relativa no caminho
            int posicaoRelativa = (posicaoInicialJogador + posicao) % caminho.length;
            if (emRetaFinal) {
                // Se está na reta final, só pode andar dentro dela
                Point[] caminhoFinal = cor.equals(Color.BLUE) ? Movimentacao.caminhoCianoFinal : Movimentacao.caminhoRosaFinal;
                if (posicaoFinal + passos >= caminhoFinal.length) {
                    JOptionPane.showMessageDialog(null, "Caminho válido ultrapassado!");
                    return;
                }
                // Anima o movimento dentro da reta final
                Timer timer = new Timer(200, null);
                final int[] contador = {0};
                timer.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (contador[0] < passos) {
                            posicaoFinal++;
                            x = caminhoFinal[posicaoFinal].x;
                            y = caminhoFinal[posicaoFinal].y;
                            tabuleiro.repaint();
                            contador[0]++;
                        } else {
                            timer.stop();
                            if (posicaoFinal == caminhoFinal.length - 1) {
                                JOptionPane.showMessageDialog(null, "Chegou ao final!");
                                if (getJogador() != null) {
                                    tabuleiro.verificarVitoria(getJogador());
                                }
                            }
                        }
                    }
                });
                timer.start();
                return;
            }
            // Calcula casas até a entrada da reta final
            int idxEntradaReta = cor.equals(Color.BLUE) ? 51 : 25;
            int casasAteEntrada = (idxEntradaReta - posicaoRelativa + caminho.length) % caminho.length;
            if (casasAteEntrada == 0 && passos == 1) {
                // Está na casa de entrada e tirou 1: entra na reta final
                emRetaFinal = true;
                posicaoFinal = 0;
                Point[] caminhoFinal = cor.equals(Color.BLUE) ? Movimentacao.caminhoCianoFinal : Movimentacao.caminhoRosaFinal;
                x = caminhoFinal[0].x;
                y = caminhoFinal[0].y;
                tabuleiro.repaint();
                // Verifica vitória ao entrar na reta final (caso seja a última peça)
                if (getJogador() != null) {
                    tabuleiro.verificarVitoria(getJogador());
                }
                return;
            } else if (passos > casasAteEntrada) {
                // Não pode avançar além da entrada da reta final
                JOptionPane.showMessageDialog(null, "Movimento inválido: não pode avançar além da entrada da reta final!");
                return;
            } else if (passos == casasAteEntrada) {
                // Vai parar exatamente na casa de entrada da reta final e já entra automaticamente na reta final
                Timer timer = new Timer(250, null);
                final int[] contador = {0};
                timer.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (contador[0] < passos) {
                            posicao = (posicao + 1) % caminho.length;
                            int posRel = (posicaoInicialJogador + posicao) % caminho.length;
                            x = caminho[posRel].x;
                            y = caminho[posRel].y;
                            tabuleiro.repaint();
                            // Captura a cada passo no caminho comum
                            if (estaAtiva() && getPosicao() != -1) {
                                if (cor.equals(Color.BLUE)) {
                                    tabuleiro.verificarCaptura(Pecas.this, tabuleiro.getJogador2().getPecas());
                                } else if (cor.equals(Color.MAGENTA)) {
                                    tabuleiro.verificarCaptura(Pecas.this, tabuleiro.getJogador1().getPecas());
                                }
                            }
                            contador[0]++;
                        } else {
                            timer.stop();
                            // Atualiza o tabuleiro antes de entrar na reta final
                            tabuleiro.repaint();
                            // Entrou automaticamente na reta final
                            emRetaFinal = true;
                            posicaoFinal = 0;
                            Point[] caminhoFinal = cor.equals(Color.BLUE) ? Movimentacao.caminhoCianoFinal : Movimentacao.caminhoRosaFinal;
                            x = caminhoFinal[0].x;
                            y = caminhoFinal[0].y;
                            tabuleiro.repaint();
                            // Verifica vitória ao entrar na reta final (caso seja a última peça)
                            if (getJogador() != null) {
                                tabuleiro.verificarVitoria(getJogador());
                            }
                        }
                    }
                });
                timer.start();
                return;
            }
            // Caminho comum normal: anima o movimento passo a passo
            Timer timer = new Timer(250, null);
            final int[] contador = {0};
            timer.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (contador[0] < passos) {
                        posicao = (posicao + 1) % caminho.length;
                        int posRel = (posicaoInicialJogador + posicao) % caminho.length;
                        x = caminho[posRel].x;
                        y = caminho[posRel].y;
                        tabuleiro.repaint();
                        // Captura a cada passo no caminho comum
                        if (estaAtiva() && getPosicao() != -1) {
                            if (cor.equals(Color.BLUE)) {
                                tabuleiro.verificarCaptura(Pecas.this, tabuleiro.getJogador2().getPecas());
                            } else if (cor.equals(Color.MAGENTA)) {
                                tabuleiro.verificarCaptura(Pecas.this, tabuleiro.getJogador1().getPecas());
                            }
                        }
                        contador[0]++;
                    } else {
                        timer.stop();
                        tabuleiro.repaint();
                    }
                }
            });
            timer.start();
        }
    }

    // Ativa a peça e coloca no início do caminho
    public void ativar(){
        this.ativa = true;
        this.posicao = 0;
        int posRelativa = (posicaoInicialJogador + posicao) % caminho.length;
        this.x = caminho[posRelativa].x;
        this.y = caminho[posRelativa].y;
    }

    // Atualiza a posição da peça no caminho comum
    public void atualizarPosicaoNormal(){  
        int posRelativa = (posicaoInicialJogador + posicao) % caminho.length;
        this.x = caminho[posRelativa].x;
        this.y = caminho[posRelativa].y;
    }

    /**
     * Atualiza a posição gráfica (x, y) da peça com base na posição lógica e no caminho.
     * Deve ser chamado após restaurar a posição lógica.
     */
    public void atualizarPosicaoGrafica() {
        if (posicao >= 0 && caminho != null && posicao < caminho.length) {
            int posRel = (posicaoInicialJogador + posicao) % caminho.length;
            x = caminho[posRel].x;
            y = caminho[posRel].y;
        } else if (posicao == -1) {
            // Se está na base, volta para a base
            x = baseX;
            y = baseY;
        }
        // Se estiver na reta final, ajuste conforme sua lógica de reta final
        // (adicione aqui se necessário)
    }

    // Retorna se a peça está ativa (fora da base)
    public boolean estaAtiva() {
        return ativa;
    }
    // Retorna a posição atual no caminho comum
    public int getPosicao(){
        return posicao;
    }
    // Retorna se a peça está na reta final
    public boolean estaNaRetaFinal(){
        return emRetaFinal;
    }
    // Incrementa a posição da peça no caminho comum
    public void incrementarPosicao(){
        posicao++;
    }

    // Getters para coordenadas e cor
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public Color getCor() {
        return cor;
    }
    // Retorna a posição na reta final
    public int getPosicaoFinal() {
        return posicaoFinal;
    }

    // Verifica se pode andar a quantidade de passos sem sair do caminho
    public boolean podeAndar(int passos) {
        return (posicao + passos) < caminho.length;
    }

    // Anima o movimento inicial da peça ao sair da base
    private void animarMovimento(JPanel painel) {
        Timer t = new Timer(100, new ActionListener() {
            int step = 0;
            @Override
            public void actionPerformed(ActionEvent e) {
                if (step == 0) {
                    int posRelativa = (posicaoInicialJogador + posicao) % caminho.length;
                    x = caminho[posRelativa].x;
                    y = caminho[posRelativa].y;
                    painel.repaint();
                }
                ((Timer) e.getSource()).stop();
            }
        });
        t.start();
    }

    // Volta a peça para a base, resetando todos os estados
    public void voltarBase(){
        this.posicao = -1;
        this.ativa = false;
        this.emRetaFinal = false;
        this.posicaoFinal = 0;
        this.x = baseX;
        this.y = baseY;
    }

    // Define o jogador dono da peça
    public void setDono(Jogadores dono) {
        this.dono = dono;
    }
    // Retorna o jogador dono da peça
    public Jogadores getJogador() {
        return dono;
    }

    /**
     * Define a coordenada X da peça no tabuleiro (posição gráfica).
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Define a coordenada Y da peça no tabuleiro (posição gráfica).
     */
    public void setY(int y) {
        this.y = y;
    }

    /**
     * Define a posição lógica da peça no percurso do jogo.
     */
    public void setPosicao(int posicao) {
        this.posicao = posicao;
    }

    /**
     * Define se a peça está na reta final.
     */
    public void setRetaFinal(boolean retaFinal) {
        this.emRetaFinal = retaFinal;
    }
}









