package projeto.projetografos;

/**
 * Tela2: janela de resultado da conversão para grafo de aresta.
 *
 * Exibe:
 *   - A matriz do grafo de aresta em formato texto
 *   - Botão para converter um novo arquivo sem fechar o programa (req. 4)
 *   - Botão para abrir a Tela3 com a visualização gráfica do grafo original
 */
public class Tela2 extends javax.swing.JFrame {

    // armazena o resultado da conversão para exibir na área de saída
    public String transmissor = "Aguardando conversão...";

    // armazena a matriz original para uso na visualização gráfica
    private int[][] matrizOriginal;

    /**
     * Define a matriz original (usada para abrir a visualização gráfica).
     * @param m matriz de adjacência int[][] do grafo de entrada
     */
    public void setMatriz(int[][] m) {
        this.matrizOriginal = m;
    }

    /**
     * Retorna o valor atual do transmissor.
     */
    public String getTransmissor() {
        return transmissor;
    }

    /**
     * Construtor da classe Tela2.
     * Inicializa os componentes da interface gráfica.
     */
    public Tela2() {
        initComponents();
    }

    /**
     * Atualiza a caixa de saída com o conteúdo atual do transmissor.
     */
    public void realizarAcao() {
        caixaSaida.setText(transmissor);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {


        jLabel1       = new javax.swing.JLabel();
        jScrollPane2  = new javax.swing.JScrollPane();
        caixaSaida    = new javax.swing.JTextArea();
        jLabel2       = new javax.swing.JLabel();
        caixaNovoArq  = new javax.swing.JFormattedTextField();
        btnNovoArq    = new javax.swing.JButton();
        btnVerGrafo   = new javax.swing.JButton();


        // janela não encerra o programa ao fechar — apenas se esconde (req. 4)
        setDefaultCloseOperation(javax.swing.WindowConstants.HIDE_ON_CLOSE);
        setTitle("Grafo de Aresta — Resultado");
        setMinimumSize(new java.awt.Dimension(720, 700));
        setSize(new java.awt.Dimension(720, 700));
        getContentPane().setLayout(null);
        getContentPane().setBackground(new java.awt.Color(30, 30, 50));

        // título
        jLabel1.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 22));
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("** RESULTADO — GRAFO DE ARESTA **");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(30, 20, 660, 40);

        // área de saída do resultado (texto da matriz de aresta)
        caixaSaida.setColumns(20);
        caixaSaida.setRows(5);
        caixaSaida.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 13));
        caixaSaida.setEditable(false);
        caixaSaida.setBackground(new java.awt.Color(20, 20, 40));
        caixaSaida.setForeground(new java.awt.Color(180, 255, 180));
        caixaSaida.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                // atualiza o conteúdo toda vez que a tela é exibida
                realizarAcao();
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) { }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) { }
        });
        jScrollPane2.setViewportView(caixaSaida);
        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(30, 75, 660, 380);

        // rótulo do campo de novo arquivo
        jLabel2.setFont(new java.awt.Font("Dialog", java.awt.Font.PLAIN, 13));
        jLabel2.setForeground(new java.awt.Color(180, 200, 255));
        jLabel2.setText("Converter novo arquivo (digite o nome sem .txt):");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(30, 470, 400, 22);

        // campo para digitar o nome do novo arquivo (sem extensão — req. 3)
        caixaNovoArq.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                // pressionar Enter no campo também aciona a conversão
                btnNovoArqActionPerformed(evt);
            }
        });
        getContentPane().add(caixaNovoArq);
        caixaNovoArq.setBounds(30, 498, 460, 40);

        // botão: converter novo arquivo sem fechar o programa (req. 4)
        btnNovoArq.setText("Converter");
        btnNovoArq.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 14));
        btnNovoArq.setBackground(new java.awt.Color(50, 120, 220));
        btnNovoArq.setForeground(java.awt.Color.WHITE);
        btnNovoArq.setOpaque(true);
        btnNovoArq.setBorderPainted(false);
        btnNovoArq.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNovoArqActionPerformed(evt);
            }
        });
        getContentPane().add(btnNovoArq);
        btnNovoArq.setBounds(500, 498, 190, 40);

        // botão: abrir visualização gráfica do grafo (Tela3)
        btnVerGrafo.setText("🔵  Ver Grafo Desenhado");
        btnVerGrafo.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 14));
        btnVerGrafo.setBackground(new java.awt.Color(30, 150, 90));
        btnVerGrafo.setForeground(java.awt.Color.WHITE);
        btnVerGrafo.setOpaque(true);
        btnVerGrafo.setBorderPainted(false);
        btnVerGrafo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerGrafoActionPerformed(evt);
            }
        });
        getContentPane().add(btnVerGrafo);
        btnVerGrafo.setBounds(30, 555, 660, 48);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Converte um novo arquivo digitado pelo usuário sem fechar o programa.
     * Lê o arquivo pelo nome (sem extensão), parseia a matriz e atualiza a tela.
     * Requisito 4: o programa nunca é encerrado entre conversões.
     */
    private void btnNovoArqActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoArqActionPerformed
        String nomeArquivo = caixaNovoArq.getText().trim();

        if (nomeArquivo.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Digite o nome do arquivo antes de converter.",
                "Campo vazio", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        // lê o arquivo e obtém a matriz de adjacência
        LerArquivo lerArquivo = new LerArquivo(nomeArquivo);
        int[][] matriz = lerArquivo.getMatrizAdjacencia();

        if (matriz.length == 0) {
            // exibe a mensagem de erro mas NÃO fecha o programa (req. 4)
            transmissor = lerArquivo.getConteudoArquivo();
        } else {
            // guarda a matriz para a visualização e converte
            this.matrizOriginal = matriz;
            transmissor = Conversora.conversorGrafoDeAresta(matriz);
        }

        realizarAcao();
        caixaNovoArq.setText(""); // limpa o campo para o próximo uso
    }//GEN-LAST:event_btnNovoArqActionPerformed

    /**
     * Abre a Tela3 com a visualização gráfica do grafo de adjacência original.
     * Usa DISPOSE_ON_CLOSE na Tela3 para que fechar a visualização não encerre
     * o programa principal (req. 4).
     */
    private void btnVerGrafoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerGrafoActionPerformed
        if (matrizOriginal == null || matrizOriginal.length == 0) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Nenhum grafo convertido ainda. Converta primeiro.",
                "Grafo indisponível", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        // abre a janela de visualização gráfica
        Tela3 tela3 = new Tela3(matrizOriginal);
        tela3.setVisible(true);
    }//GEN-LAST:event_btnVerGrafoActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea      caixaSaida;
    private javax.swing.JFormattedTextField caixaNovoArq;
    private javax.swing.JButton        btnNovoArq;
    private javax.swing.JButton        btnVerGrafo;
    private javax.swing.JLabel         jLabel1;
    private javax.swing.JLabel         jLabel2;
    private javax.swing.JScrollPane    jScrollPane2;
    // End of variables declaration//GEN-END:variables
}
