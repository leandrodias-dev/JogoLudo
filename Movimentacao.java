/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetojogoludo;
import java.awt.Point;
import javax.swing.JPanel;

/**
 *
 * @author Usuario
 */
public interface Movimentacao {
    
     public static final Point[] caminho = {
        // Caminho superior (lado Ciano)
        new Point(160, 50),  // 0
        new Point(185, 50),  // 1
        new Point(210, 50),  // 2
        new Point(210, 75),  // 3
        new Point(210, 100), // 4
        new Point(210, 125), // 5
        new Point(210, 150), // 6
        new Point(210, 175), // 7

        // Caminho lado direito (lado Laranja)
        new Point(235, 200), // 8
        new Point(260, 200), // 9
        new Point(285, 200), // 10
        new Point(310, 200), // 11
        new Point(335, 200), // 12
        new Point(360, 200), // 13
        new Point(360, 225), // 14
        new Point(360, 250), // 15

        // Caminho inferior (lado Rosa)
        new Point(335, 275), // 16
        new Point(310, 275), // 17
        new Point(285, 275), // 18
        new Point(260, 275), // 19
        new Point(235, 275), // 20
        new Point(210, 275), // 21
        new Point(210, 300), // 22
        new Point(210, 325), // 23
        new Point(210, 350), // 24
        new Point(210, 375), // 25
        new Point(210, 400), // 26

        // Caminho lado esquerdo (lado Cinza)
        new Point(185, 400), // 27
        new Point(160, 400), // 28
        new Point(135, 400), // 29
        new Point(110, 400), // 30
        new Point(85, 400),  // 31
        new Point(60, 400),  // 32
        new Point(60, 375),  // 33
        new Point(60, 350),  // 34
        new Point(60, 325),  // 35
        new Point(60, 300),  // 36
        new Point(60, 275),  // 37

        // Caminho superior esquerdo para cima (em direção ao centro)
        new Point(35, 250),  // 38
        new Point(35, 225),  // 39
        new Point(35, 200),  // 40

        // Caminho indo para o centro (lado cinza para o meio)
        new Point(60, 200),  // 41
        new Point(85, 200),  // 42
        new Point(110, 200), // 43
        new Point(135, 200), // 44
        new Point(160, 200), // 45
        new Point(160, 175), // 46
        new Point(160, 150), // 47
        new Point(160, 125), // 48
        new Point(160, 100), // 49
        new Point(160, 75),  // 50
              
    };
     
    
    

    // Caminho final do jogador Rosa (reta até o centro)
    public static final Point[] caminhoRosaFinal = {
        new Point(185, 375), // casa 25 (entrada reta final rosa)
        new Point(185, 350),
        new Point(185, 325),
        new Point(185, 300),
        new Point(185, 275),
        new Point(185, 250) // centro final rosa
    };

    // Caminho final do jogador Ciano (reta até o centro)
    public static final Point[] caminhoCianoFinal = {
        new Point(185, 75),  // casa 51 (entrada reta final ciano)
        new Point(185, 100),
        new Point(185, 125),
        new Point(185, 150),
        new Point(185, 175),
        new Point(185, 200) // centro final ciano
    };

   // Move a peça pelo número de passos sorteado no dado
   public void mover(int passos, Tabuleiro tabuleiro);
    
    
}


