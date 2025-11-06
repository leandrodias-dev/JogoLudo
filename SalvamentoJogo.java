/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetojogoludo;

/**
 *
 * @author Usuario
 */
public class SalvamentoJogo {
    
    /**
     * Salva o estado do jogo em um arquivo .txt.
     * Cada linha representa uma peça, no formato:
     * J1/J2;posicao;ativa;retaFinal
     * - J1/J2: identifica o jogador (Jogador1 ou Jogador2)
     * - posicao: posição lógica da peça no percurso
     * - ativa: true se a peça está ativa no tabuleiro, false se está na base
     * - retaFinal: true se a peça está na reta final, false caso contrário
     * O método percorre todas as peças dos dois jogadores e grava seu estado.
     */
    public static void salvar(String caminhoArquivo, Tabuleiro tabuleiro) {
        try (java.io.PrintWriter writer = new java.io.PrintWriter(caminhoArquivo)) {
            for (Pecas p : tabuleiro.getJogador1().getPecas()) {
                writer.println("J1;" + p.getPosicao() + ";" + p.estaAtiva() + ";" + p.estaNaRetaFinal());
            }
            for (Pecas p : tabuleiro.getJogador2().getPecas()) {
                writer.println("J2;" + p.getPosicao() + ";" + p.estaAtiva() + ";" + p.estaNaRetaFinal());
            }
        } catch (Exception e) {
            System.out.println("Erro ao salvar o jogo: " + e.getMessage());
        }
    }

    /**
     * Carrega o estado do jogo a partir de um arquivo .txt.
     * O formato deve ser o mesmo do método salvar.
     * Para cada linha, identifica o jogador e restaura o estado da peça:
     * - Ativa ou volta para base conforme o valor salvo
     * - Define a posição lógica e se está na reta final
     * - Atualiza a posição gráfica da peça no tabuleiro
     * Após restaurar todas as peças, chama resetarEstadoAposCarregar() para garantir
     * que o tabuleiro e a interface estejam sincronizados e prontos para continuar o jogo.
     */
    public static void carregar(String caminhoArquivo, Tabuleiro tabuleiro) {
        try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(caminhoArquivo))) {
            String linha;
            int idxJ1 = 0, idxJ2 = 0;
            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(";");
                if (partes.length == 4) {
                    String jogador = partes[0];
                    int pos = Integer.parseInt(partes[1]);
                    boolean ativa = Boolean.parseBoolean(partes[2]);
                    boolean retaFinal = Boolean.parseBoolean(partes[3]);
                    Pecas p;
                    if (jogador.equals("J1")) {
                        p = tabuleiro.getJogador1().getPecas()[idxJ1++];
                    } else {
                        p = tabuleiro.getJogador2().getPecas()[idxJ2++];
                    }
                    // Primeiro ativa ou volta para base
                    if (ativa) {
                        p.ativar();
                    } else {
                        p.voltarBase();
                    }
                    // Depois define a posição e reta final
                    p.setPosicao(pos);
                    p.setRetaFinal(retaFinal);
                    // Por fim, atualiza a posição gráfica
                    p.atualizarPosicaoGrafica();
                }
            }
            // Garante que o tabuleiro e a interface estejam prontos após o carregamento
            tabuleiro.resetarEstadoAposCarregar();
            tabuleiro.repaint();
        } catch (Exception e) {
            System.out.println("Erro ao carregar o jogo: " + e.getMessage());
        }
    }
}
