package projeto.projetografos;

import javax.swing.*;
import java.awt.*;

/**
 * Tela3: janela dedicada à visualização gráfica do grafo de adjacência.
 * Exibe os vértices e arestas desenhados com layout força-dirigida (Fruchterman-Reingold),
 * que minimiza o cruzamento de arestas sem que o usuário precise configurar nada.
 */
public class Tela3 extends JFrame {

    /**
     * Construtor da Tela3.
     * Recebe a matriz de adjacência e monta a janela com o painel de desenho.
     *
     * @param matriz matriz de adjacência int[][] do grafo a ser desenhado
     */
    public Tela3(int[][] matriz) {
        inicializarComponentes(matriz);
    }

    /**
     * Monta a interface da janela de visualização.
     */
    private void inicializarComponentes(int[][] matriz) {
        setTitle("Visualização do Grafo de Adjacência");
        setSize(820, 680);
        // usa DISPOSE_ON_CLOSE para não encerrar o programa ao fechar esta janela
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(18, 18, 36));

        // título da janela
        JLabel titulo = new JLabel("Grafo de Adjacência — Visualização", JLabel.CENTER);
        titulo.setFont(new Font("Dialog", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(BorderFactory.createEmptyBorder(14, 0, 8, 0));
        add(titulo, BorderLayout.NORTH);

        // painel que realiza o desenho do grafo com Fruchterman-Reingold
        GrafoPanel painelGrafo = new GrafoPanel(matriz);
        add(painelGrafo, BorderLayout.CENTER);

        // legenda na parte inferior
        JLabel dica = new JLabel(
            "Vértices numerados a partir de 1  |  Arestas em azul = conexões da matriz de adjacência",
            JLabel.CENTER);
        dica.setFont(new Font("Dialog", Font.ITALIC, 12));
        dica.setForeground(new Color(140, 160, 200));
        dica.setBorder(BorderFactory.createEmptyBorder(6, 0, 12, 0));
        add(dica, BorderLayout.SOUTH);

        setLocationRelativeTo(null); // centraliza na tela
    }
}
