package projeto.projetografos;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

/**
 * Painel que renderiza o grafo visualmente usando o algoritmo de layout
 * força-dirigida de Fruchterman-Reingold, que distribui os vértices de
 * forma a minimizar cruzamentos de arestas.
 */
public class GrafoPanel extends JPanel {

    private final int[][] matriz;
    private final int n;          // número de vértices
    private final double[] posX;  // posição X de cada vértice
    private final double[] posY;  // posição Y de cada vértice

    private static final int RAIO_VERTICE = 22;
    private static final int PADDING      = 70;
    // Área de referência usada durante o cálculo do layout
    private static final double W_REF = 780;
    private static final double H_REF = 560;

    /**
     * Cria o painel a partir de uma matriz de adjacência.
     * @param matriz matriz de adjacência int[][]
     */
    public GrafoPanel(int[][] matriz) {
        // usa apenas o quadrado n×n para grafos com linhas/colunas diferentes
        int linhas = matriz.length;
        int colunas = (linhas > 0) ? matriz[0].length : 0;
        this.n = Math.min(linhas, colunas);
        this.matriz = matriz;
        this.posX = new double[n];
        this.posY = new double[n];

        setBackground(new Color(18, 18, 36));
        setPreferredSize(new Dimension(780, 560));

        // 1. Inicia vértices em círculo para evitar sobreposição total
        iniciarCirculo();
        // 2. Aplica força-dirigida para afastar vértices não-ligados e aproximar ligados
        // Complexidade O(iterações × n²): dois loops encaixados por iteração
        fruchtermanReingold(600);
    }

    /**
     * Posiciona todos os vértices igualmente espaçados num círculo.
     */
    private void iniciarCirculo() {
        double cx = W_REF / 2;
        double cy = H_REF / 2;
        double r  = Math.min(W_REF, H_REF) / 2.0 - PADDING;
        for (int i = 0; i < n; i++) {
            double angulo = 2 * Math.PI * i / n - Math.PI / 2;
            posX[i] = cx + r * Math.cos(angulo);
            posY[i] = cy + r * Math.sin(angulo);
        }
    }

    /**
     * Algoritmo de layout força-dirigida (Fruchterman-Reingold).
     * Vértices conectados se atraem; todos os pares se repelem.
     * A "temperatura" diminui a cada iteração, estabilizando o layout.
     *
     * @param iteracoes número de iterações do algoritmo
     */
    private void fruchtermanReingold(int iteracoes) {
        double area = W_REF * H_REF;
        // k: distância ideal entre dois vértices
        double k    = Math.sqrt(area / Math.max(1, n));
        double temp = W_REF / 8.0;
        double resfriamento = temp / (iteracoes + 1);

        double[] dx = new double[n];
        double[] dy = new double[n];

        // Complexidade O(iterações × n²): laço principal com dois sub-laços em n
        for (int iter = 0; iter < iteracoes; iter++) {

            // Zera deslocamentos
            for (int i = 0; i < n; i++) { dx[i] = 0; dy[i] = 0; }

            // Força repulsiva entre todos os pares de vértices
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (i == j) continue;
                    double ddx  = posX[i] - posX[j];
                    double ddy  = posY[i] - posY[j];
                    double dist = Math.max(0.5, Math.sqrt(ddx * ddx + ddy * ddy));
                    double fRep = (k * k) / dist; // fr(d) = k²/d
                    dx[i] += (ddx / dist) * fRep;
                    dy[i] += (ddy / dist) * fRep;
                }
            }

            // Força atrativa entre vértices conectados por aresta
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    if (matriz[i][j] != 1) continue;
                    double ddx  = posX[i] - posX[j];
                    double ddy  = posY[i] - posY[j];
                    double dist = Math.max(0.5, Math.sqrt(ddx * ddx + ddy * ddy));
                    double fAtr = (dist * dist) / k; // fa(d) = d²/k
                    dx[i] -= (ddx / dist) * fAtr;
                    dy[i] -= (ddy / dist) * fAtr;
                    dx[j] += (ddx / dist) * fAtr;
                    dy[j] += (ddy / dist) * fAtr;
                }
            }

            // Aplica deslocamento limitado pela temperatura atual
            for (int i = 0; i < n; i++) {
                double dlen = Math.max(0.01, Math.sqrt(dx[i] * dx[i] + dy[i] * dy[i]));
                posX[i] += (dx[i] / dlen) * Math.min(dlen, temp);
                posY[i] += (dy[i] / dlen) * Math.min(dlen, temp);
                // Mantém dentro da área de referência com padding
                posX[i] = Math.max(PADDING, Math.min(W_REF - PADDING, posX[i]));
                posY[i] = Math.max(PADDING, Math.min(H_REF - PADDING, posY[i]));
            }

            // Resfria a temperatura (quanto menor, menores são os movimentos)
            temp = Math.max(0.5, temp - resfriamento);
        }
    }

    /**
     * Converte posição de referência para pixel real do painel.
     */
    private int px(double refX) {
        return (int) (PADDING + (refX - PADDING) * (getWidth()  - 2.0 * PADDING) / (W_REF - 2.0 * PADDING));
    }
    private int py(double refY) {
        return (int) (PADDING + (refY - PADDING) * (getHeight() - 2.0 * PADDING) / (H_REF - 2.0 * PADDING));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (n == 0) return;

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // --- Desenha arestas ---
        g2.setStroke(new BasicStroke(2.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (j >= matriz[i].length || matriz[i][j] != 1) continue;
                int x1 = px(posX[i]), y1 = py(posY[i]);
                int x2 = px(posX[j]), y2 = py(posY[j]);
                // Sombra da aresta
                g2.setColor(new Color(0, 0, 0, 80));
                g2.drawLine(x1 + 2, y1 + 2, x2 + 2, y2 + 2);
                // Aresta colorida
                g2.setColor(new Color(90, 160, 255, 200));
                g2.drawLine(x1, y1, x2, y2);
            }
        }

        // --- Desenha vértices ---
        for (int i = 0; i < n; i++) {
            int cx = px(posX[i]);
            int cy = py(posY[i]);
            int r  = RAIO_VERTICE;

            // Sombra do vértice
            g2.setColor(new Color(0, 0, 0, 100));
            g2.fillOval(cx - r + 3, cy - r + 3, r * 2, r * 2);

            // Preenchimento gradiente simulado: círculo externo + interno
            g2.setColor(new Color(40, 90, 200));
            g2.fillOval(cx - r, cy - r, r * 2, r * 2);
            g2.setColor(new Color(80, 140, 255));
            g2.fillOval(cx - r + 4, cy - r + 4, r * 2 - 8, r * 2 - 8);

            // Borda do vértice
            g2.setColor(new Color(180, 220, 255));
            g2.setStroke(new BasicStroke(2f));
            g2.drawOval(cx - r, cy - r, r * 2, r * 2);

            // Rótulo do vértice (número, iniciando em 1)
            String label = String.valueOf(i + 1);
            g2.setFont(new Font("Dialog", Font.BOLD, 14));
            g2.setColor(Color.WHITE);
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(label,
                cx - fm.stringWidth(label) / 2,
                cy + fm.getAscent() / 2 - 2);
        }
    }
}
