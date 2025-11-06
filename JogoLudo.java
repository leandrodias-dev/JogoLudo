/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetojogoludo;
import java.awt.*;
import javax.swing.*;

/**
 *
 * @author Usuario
 */
public class JogoLudo{
    public static void main(String[] args) {
        JFrame tabuleiroFrame = new JFrame();
        tabuleiroFrame.setSize(400, 700);
        tabuleiroFrame.setLocationRelativeTo(null);
        tabuleiroFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        tabuleiroFrame.setTitle("Jogo Ludo");
        tabuleiroFrame.setResizable(false);
        tabuleiroFrame.setLayout(null);
        
        Tabuleiro painelTabuleiro = new Tabuleiro();
        tabuleiroFrame.add(painelTabuleiro);
        tabuleiroFrame.setVisible(true);
    }
}


