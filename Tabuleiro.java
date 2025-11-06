/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetojogoludo;

import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.Random;
import javax.swing.*;

/**
 *
 * @author Usuario
 */
public class Tabuleiro extends JPanel implements MouseListener, KeyListener{
   
    //variaveis dos triangulos do meio 
    int x = 10;
    int y = 50;
    int width = 25;
    int height = 25;
     
   private Pecas pecaSelecionada = null;
   private final Random random = new Random();
   private int valorDado = 0;
   private boolean dadoRolado = false;
   private int jogadorAtual = 0; // 0 = Azul, 1 = Rosa
   private Jogador1 jogador1;
   private Jogador2 jogador2;
   private JButton btnSalvar;
   private JButton btnCarregar;
        
    public Tabuleiro(){
        int[][] posicoesIniciaisAzul = {
            {270, 95}, {270, 140}, {325, 95}, {325, 140}
        };
        int[][] posicoesIniciaisRosa = {
            {45, 320}, {45, 365}, {100, 320}, {100, 365}
        };
        jogador1 = new Jogador1(caminho, 1, posicoesIniciaisAzul); // Jogador1 sempre azul
        jogador2 = new Jogador2(caminho, 27, posicoesIniciaisRosa); // Jogador2 sempre rosa
        setFocusable(true);
        requestFocusInWindow();
        setBounds(-5,0,400,700);
        setLayout(null);
        addMouseListener(this);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER && !dadoRolado) {
                    valorDado = random.nextInt(6) + 1;
                    dadoRolado = true;
                    repaint(); // mostra o valor do dado na tela
                }
            }
        });
        
        btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(300, 10, 80, 30);
        btnSalvar.addActionListener(e -> {
            SalvamentoJogo.salvar("jogo_salvo.txt", this);
            JOptionPane.showMessageDialog(this, "Jogo salvo com sucesso!");
        });
        add(btnSalvar);

        btnCarregar = new JButton("Carregar");
        btnCarregar.setBounds(15, 10, 90, 30);
        btnCarregar.addActionListener(e -> {
            SalvamentoJogo.carregar("jogo_salvo.txt", this);
            JOptionPane.showMessageDialog(this, "Jogo carregado com sucesso!");
        });
        add(btnCarregar);
    }
    
        

       
    

    public static final Point[] caminho = {
        // Caminho superior (lado Ciano)
        new Point(210,50), //0
        new Point(210, 75),  // 1
        new Point(210, 100), // 2
        new Point(210, 125), // 3
        new Point(210, 150), // 4
        new Point(210, 175), // 5

        // Caminho lado direito (lado Laranja)
        new Point(235, 200), // 6
        new Point(260, 200), // 7
        new Point(285, 200), // 8
        new Point(310, 200), // 9
        new Point(335, 200), // 10
        new Point(360, 200), // 11 (20x25 casa)
        new Point(360, 225), // 12
        new Point(360, 250), // 13

        // Caminho inferior (lado Rosa)
        new Point(335, 250), // 14
        new Point(310, 250), // 15
        new Point(285, 250), // 16
        new Point(260, 250), // 17
        new Point(235, 250), // 18
        new Point(210, 275), // 19
        new Point(210, 300), // 20
        new Point(210, 325), // 21
        new Point(210, 350), // 22
        new Point(210, 375), // 23
        new Point(210, 400), // 24

        // Caminho lado esquerdo (lado Cinza)
        new Point(185, 400), // 25
        new Point(160, 400), // 26
        new Point(160, 375), // 27
        new Point(160, 350), // 28
        new Point(160, 325),  // 29
        new Point(160, 300),  // 30
        new Point(160, 275),  // 31
        new Point(135, 250),  // 32
        new Point(110, 250),  // 33
        new Point(85, 250),  // 34
        new Point(60, 250),  // 35

        // Caminho superior esquerdo para cima (em direção ao centro)
        new Point(35, 250),  // 36
        new Point(15, 250),  // 37
        new Point(15, 225),  // 38

        // Caminho indo para o centro (lado cinza para o meio)
        new Point(15, 200),  // 39
        new Point(35, 200),  // 40
        new Point(60, 200), // 41
        new Point(85, 200), // 42
        new Point(110, 200), // 43
        new Point(135, 200), // 44
        new Point(160, 175), // 45
        new Point(160, 150), // 46
        new Point(160, 125), // 47
        new Point(160, 100),  // 48

        // Caminho de chegada (centro)
        new Point(160, 75),  // 49 
        new Point(160, 50), // 50 
        new Point(185, 50), // 51
    };


    
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
                
        //quadrado do jogador cinza
        g.setColor(Color.GRAY);
        g.fillRect(15, 50, 145, 150);
        g.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(2));//espessura das bordas
        g.drawRect(15, 50, 145, 150);
        g.setColor(Color.WHITE);
        g.fillRect(35, 85, 100, 90);
        g.setColor(Color.BLACK);
        g.fillOval(45, 95, 20, 20);
        g.fillOval(45, 140, 20, 20);
        g.fillOval(100, 95, 20, 20);
        g.fillOval(100, 140, 20, 20);
        //quadrado do jogador Ciano
        g.setColor(Color.CYAN);
        g.fillRect(235, 50, 145, 150);
        g.setColor(Color.BLACK);
        g.drawRect(235, 50, 145, 150);
        g.setColor(Color.WHITE);
        g.fillRect(260, 85, 100, 90);
        g.setColor(Color.BLACK);
        g.fillOval(270, 95, 20, 20);
        g.fillOval(270, 140, 20, 20);
        g.fillOval(325, 95, 20, 20);
        g.fillOval(325, 140, 20, 20);
        //quadrado do jogador Rosa
        g.setColor(Color.PINK);
        g.fillRect(15, 275, 145, 150);
        g.setColor(Color.BLACK);
        g.drawRect(15, 275, 145, 150);
        g.setColor(Color.WHITE);
        g.fillRect(35, 310, 100, 90);
        g.setColor(Color.BLACK);
        g.fillOval(45, 320, 20, 20);
        g.fillOval(45, 365, 20, 20);
        g.fillOval(100, 320, 20, 20);
        g.fillOval(100, 365, 20, 20);
        //quadrado do jogador Laranja
        g.setColor(Color.ORANGE);
        g.fillRect(235, 275, 145, 150);
        g.setColor(Color.BLACK);
        g.drawRect(235, 275, 145, 150);
        g.setColor(Color.WHITE);
        g.fillRect(260, 310, 100, 90);
        g.setColor(Color.BLACK);
        g.fillOval(270, 320, 20, 20);
        g.fillOval(270, 365, 20, 20);
        g.fillOval(325, 320, 20, 20);
        g.fillOval(325, 365, 20, 20);

        // 3. Triângulos do meio 
        g.setColor(Color.GRAY);
        int pontosX0[] = {x+(6*width),x+(6*width),x+15+(7*width)};
        int pontosY0[] = {y+(6*height),y+(9*height),y+15+(7*width)};
        int npontos = 3;
        g.fillPolygon(pontosX0, pontosY0, npontos);

        g.setColor(Color.ORANGE);
        int xpontos1[] = {x+(9*width),x+(9*width),x+15+(7*width)};
        int ypontos1[] = {y+(6*height),y+(9*height),y+15+(7*width)};
        int npontos1 = 3;
        g.fillPolygon(xpontos1, ypontos1, npontos1);

        g.setColor(Color.CYAN); 
        int xpontos2[] = {x+(6*width),x+(9*width), x+15+(7*width)};
        int ypontos2[] = {y+(6*height),y+(6*height),y+15+(7*width)};
        int npontos2= 3;
        g.fillPolygon(xpontos2,ypontos2,npontos2);

        g.setColor(Color.PINK);
        int xpontos3[] = {x+(6*width),x+(9*width), x+15+(7*width)};
        int ypontos3[] = {y+(9*height),y+(9*height),y+15+(7*width)};
        int npontos3= 3;
        g.fillPolygon(xpontos3,ypontos3,npontos3); 


        g.setColor(Color.BLACK);//caminho em cima dos triangulos
        g.drawRect(160, 50, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(185, 50, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(210, 50, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(160, 75, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(185, 75, 25, 25);
        g.setColor(Color.CYAN);//quadrados coloridos
        g.fillRect(186, 76, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(210, 75, 25, 25);
        g.setColor(Color.CYAN);// quadrados coloridos
        g.fillRect(210, 76, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(160, 100, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(185, 100, 25, 25);
        g.setColor(Color.CYAN);//quadrados coloridos
        g.fillRect(186, 101, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(210, 100, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(160, 125, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(185, 125, 25, 25);
        g.setColor(Color.CYAN);//quadrados coloridos
        g.fillRect(186, 126, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(210, 125, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(160, 150, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(185, 150, 25, 25);
        g.setColor(Color.CYAN);//quadrados coloridos
        g.fillRect(186, 151, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(210, 150, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(160, 175, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(185, 175, 25, 25);
        g.setColor(Color.CYAN);//quadrados coloridos
        g.fillRect(186, 176, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(210, 175, 25, 25);

        //caminho a esquerda dos triangulos
        g.setColor(Color.BLACK);
        g.drawRect(15, 200, 20, 25);
        g.setColor(Color.BLACK);
        g.drawRect(15, 225, 20, 25);
        g.setColor(Color.BLACK);
        g.drawRect(15, 250, 20, 25);
        g.setColor(Color.BLACK);
        g.drawRect(35, 200, 25, 25);
        g.setColor(Color.GRAY);//quadrados coloridos
        g.fillRect(36, 201, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(35, 225, 25, 25);
        g.setColor(Color.GRAY);//quadrados coloridos
        g.fillRect(36, 226, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(35, 250, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(60, 200, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(60, 225, 25, 25);
        g.setColor(Color.GRAY);//quadrados coloridos
        g.fillRect(61, 226, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(60, 250, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(85, 200, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(85, 225, 25, 25);
        g.setColor(Color.GRAY);
        g.fillRect(86, 226, 25, 25);//quadrados coloridos 
        g.setColor(Color.BLACK);
        g.drawRect(85, 250, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(110, 200, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(110, 225, 25, 25);
        g.setColor(Color.GRAY);//quadrados coloridos
        g.fillRect(111, 226, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(110, 250, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(135, 200, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(135, 225, 25, 25);
        g.setColor(Color.GRAY);//quadrados coloridos
        g.fillRect(135, 226, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(135, 250, 25, 25);

        //caminho abaixo dos triangulos
        g.setColor(Color.BLACK);
        g.drawRect(160, 275, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(185, 275, 25, 25);
        g.setColor(Color.PINK);//quadrados coloridos
        g.fillRect(186, 276, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(210, 275, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(160, 300, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(185, 300, 25, 25);
        g.setColor(Color.PINK);//quadrados coloridos
        g.fillRect(186, 301, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(210, 300, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(160, 325, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(185, 325, 25, 25);
        g.setColor(Color.PINK);//quadrados coloridos
        g.fillRect(186, 326, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(210, 325, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(160, 350, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(185, 350, 25, 25);
        g.setColor(Color.PINK);//quadrados coloridos
        g.fillRect(186, 351, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(210, 350, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(160, 375, 25, 25);
        g.setColor(Color.PINK);//quadrados coloridos
        g.fillRect(160, 376, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(185, 375, 25, 25);
        g.setColor(Color.PINK);//quadrados coloridos
        g.fillRect(186, 376, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(210, 375, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(160, 400, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(185, 400, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(210, 400, 25, 25);

        //caminho a direita dos triangulos
        g.setColor(Color.BLACK);
        g.drawRect(235, 200, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(235, 225, 25, 25);
        g.setColor(Color.ORANGE);//quadrados coloridos
        g.fillRect(235, 226, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(235, 250, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(260, 200, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(260, 225, 25, 25);
        g.setColor(Color.ORANGE);//quadrados coloridos
        g.fillRect(260, 226, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(260, 250, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(285, 200, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(285, 225, 25, 25);
        g.setColor(Color.ORANGE);//quadrados coloridos
        g.fillRect(286, 226, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(285, 250, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(310, 200, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(310, 225, 25, 25);
        g.setColor(Color.ORANGE);//quadrados coloridos
        g.fillRect(311, 226, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(310, 250, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(335, 200, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(335, 225, 25, 25);
        g.setColor(Color.ORANGE);//quadrados coloridos
        g.fillRect(336, 226, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(335, 250, 25, 25);
        g.setColor(Color.ORANGE);//quadrados coloridos
        g.fillRect(335, 251, 25, 25);
        g.setColor(Color.BLACK);
        g.drawRect(360, 200, 20, 25);
        g.setColor(Color.BLACK);
        g.drawRect(360, 225, 20, 25);
        g.setColor(Color.BLACK);
        g.drawRect(360, 250, 20, 25);


        g.drawLine(400, 445, 0, 445);

        g.setColor(Color.BLACK);
        g.drawRect(80, 470, 65, 65);

        if (dadoRolado) {
            g.setColor(Color.WHITE);
            g.fillRect(80, 470, 65, 65);
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString(String.valueOf(valorDado), 100, 510); 
         }
        g.setFont(new Font("Arial", Font.BOLD,16));
        g.drawString("Pressione Enter para rolar o dado!", 25, 570);
        g.drawString("Clique nas bolinhas para movimentá-las!", 25, 600);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD,16));
        g.drawString("Vez do jogador: " + (jogadorAtual == 0 ? "Azul":"Rosa"), 200, 510);

        for (Pecas p : jogador2.getPecas()) {
            if (p != null) p.desenhar(g);
        }
        for (Pecas p : jogador1.getPecas()) {
            if (p != null) p.desenhar(g);
        }
       
        
    } // fim do paintComponent
    
                
    // Verifica se o jogador atual venceu o jogo
    public void verificarVitoria(Jogadores jogador) {
        Pecas[] pecas = jogador.getPecas();
        boolean venceu = true;
        // Determina o tamanho do caminho final de acordo com a cor do jogador
        int caminhoFinalLength = jogador.getCor().equals(java.awt.Color.BLUE) ? Movimentacao.caminhoCianoFinal.length : Movimentacao.caminhoRosaFinal.length;
        for (Pecas p : pecas) {
            // Se alguma peça não está na última casa da reta final, ainda não venceu
            if (!p.estaNaRetaFinal() || p.getPosicaoFinal() != caminhoFinalLength - 1) {
                venceu = false;
                break;
            }
        }
        if (venceu) {
            // Exibe mensagem de vitória e reinicia o jogo
            JOptionPane.showMessageDialog(this, "Vitória do jogador " + (jogador.getCor().equals(java.awt.Color.BLUE) ? "Azul" : "Rosa") + "!");
            reiniciarJogo();
        }
    }
    
    // Reinicia o jogo, retornando todas as peças para a base e resetando variáveis de controle
    private void reiniciarJogo() {
        for (Pecas p : jogador1.getPecas()) {
            p.voltarBase(); // Volta as peças do jogador 1 para a base
        }
        for (Pecas p : jogador2.getPecas()) {
            p.voltarBase(); // Volta as peças do jogador 2 para a base
        }
        valorDado = 0; // Reseta o valor do dado
        dadoRolado = false; // Permite rolar o dado novamente
        jogadorAtual = 0; // Começa pelo jogador azul
        pecaSelecionada = null; // Nenhuma peça selecionada
        repaint(); // Atualiza a tela
    }
    
    @Override
    public void mouseClicked(MouseEvent e) {
        // Só permite ação se o dado já foi rolado
        if(!dadoRolado) return;
        int mx = e.getX();
        int my = e.getY();
        pecaSelecionada = null;
        dadoRolado = false;
        repaint();
        // Percorre as peças do jogador 1 (azul) e verifica se é a vez dele
        for (Pecas p : jogador1.getPecas()) {
            if (p.contem(mx, my) && jogadorAtual == 0) {
                p.mover(valorDado, this); // Move a peça
                verificarCaptura(p, jogador2.getPecas()); // Verifica se capturou peça adversária
                verificarVitoria(jogador1); // Verifica vitória
                pecaSelecionada = p;
                // Se não tirou 6, passa a vez para o outro jogador
                if(valorDado != 6){
                    jogadorAtual = 1;
                }
                dadoRolado = false;
                repaint();
                return;
            }
        }
        // Percorre as peças do jogador 2 (rosa) e verifica se é a vez dele
        for (Pecas p : jogador2.getPecas()) {
            if (p.contem(mx, my) && jogadorAtual == 1) {
                p.mover(valorDado, this); // Move a peça
                verificarCaptura(p, jogador1.getPecas()); // Verifica se capturou peça adversária
                verificarVitoria(jogador2); // Verifica vitória
                pecaSelecionada = p;
                // Se não tirou 6, passa a vez para o outro jogador
                if(valorDado != 6){
                    jogadorAtual = 0;
                }
                dadoRolado = false;
                repaint();
                return;
            }
        }
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER && !dadoRolado) {
            valorDado = random.nextInt(6) + 1;
            dadoRolado = true;
            repaint(); // mostra o valor do dado na tela
        }
        // ...existing code...
    }
    
    /**
     * Reseta variáveis de controle após carregar uma partida salva.
     * Garante que o jogo possa prosseguir normalmente.
     */
    public void resetarEstadoAposCarregar() {
        dadoRolado = false;
        valorDado = 0;
        pecaSelecionada = null;
        requestFocusInWindow(); // Garante que o painel receba o foco do teclado
        repaint();
    }
    
    // Verifica se uma peça atacante capturou alguma peça adversária
    public void verificarCaptura(Pecas atacante, Pecas[] adversarias){
        // Só verifica captura se a peça atacante está ativa, não está na base e não está na reta final
        if(atacante.getPosicao() == -1 || !atacante.estaAtiva() || atacante.estaNaRetaFinal()) return;
        for(Pecas inimigo : adversarias){
            // Se a peça adversária está ativa, não está na reta final e ocupa a mesma posição (x, y), ela é capturada
            if(inimigo.estaAtiva() && !inimigo.estaNaRetaFinal() && inimigo.getX() == atacante.getX() && inimigo.getY() == atacante.getY()){
                inimigo.voltarBase(); // Volta a peça capturada para a base
                repaint(); // Garante atualização visual imediata
                break;
            }
        }
    }
    
    // Métodos obrigatórios da interface MouseListener
    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
    @Override
    public void keyTyped(KeyEvent e) {}
    @Override
    public void keyReleased(KeyEvent e) {}
    
    public Jogador1 getJogador1() {
        return jogador1;
    }
    public Jogador2 getJogador2() {
        return jogador2;
    }
}


