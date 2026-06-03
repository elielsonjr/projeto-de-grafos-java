package projeto.projetografos;

import javax.swing.*;
import java.io.File;
import java.nio.file.Files;

/**
 * Tela1: janela principal do conversor de grafo de adjacência para grafo de aresta.
 *
 * O professor/usuário pode inserir a matriz de adjacência de duas formas:
 *   a) Digitando o nome de um arquivo .txt (sem extensão — req. 3)
 *      e clicando em "Carregar arquivo"
 *   b) Digitando ou colando a matriz diretamente na área de texto
 *
 * Após clicar em "Converter", o resultado é exibido na Tela2.
 * O programa permanece aberto para novas conversões (req. 4).
 */
public class Tela1 extends javax.swing.JFrame {

    // referência para a segunda tela; reutilizada entre conversões (req. 4)
    public Tela2 tela2;

    /**
     * Construtor da classe Tela1.
     * Inicializa os componentes e a segunda tela.
     */
    public Tela1() {
        initComponents();
        this.tela2 = new Tela2();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1      = new javax.swing.JLabel();
        jLabel2      = new javax.swing.JLabel();
        jLabel3      = new javax.swing.JLabel();
        jLabel4      = new javax.swing.JLabel();
        caixaArquivo = new javax.swing.JFormattedTextField();
        btnCarregar  = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        areaEntrada  = new javax.swing.JTextArea();
        btnConverter = new javax.swing.JButton();
        jSeparator1  = new javax.swing.JSeparator();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Conversor para Grafo de Aresta");
        setMinimumSize(new java.awt.Dimension(720, 680));
        setSize(new java.awt.Dimension(720, 680));
        getContentPane().setLayout(null);
        getContentPane().setBackground(new java.awt.Color(30, 30, 50));

        // --- título principal ---
        jLabel1.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 20));
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("** CONVERSOR PARA GRAFO DE ARESTA **");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 18, 680, 36);

        // --- seção: carregar por nome de arquivo (req. 3 e 4) ---
        jLabel2.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 14));
        jLabel2.setForeground(new java.awt.Color(150, 200, 255));
        jLabel2.setText("Opção 1 — Nome do arquivo (sem .txt):");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(20, 68, 400, 22);

        // campo onde o professor digita o nome do arquivo em tempo de execução
        caixaArquivo.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 15));
        caixaArquivo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                // Enter no campo aciona o carregamento (req. 3)
                btnCarregarActionPerformed(evt);
            }
        });
        getContentPane().add(caixaArquivo);
        caixaArquivo.setBounds(20, 96, 490, 38);

        // botão para carregar o arquivo pelo nome digitado
        btnCarregar.setText("Carregar arquivo");
        btnCarregar.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 13));
        btnCarregar.setBackground(new java.awt.Color(60, 150, 120));
        btnCarregar.setForeground(java.awt.Color.WHITE);
        btnCarregar.setOpaque(true);
        btnCarregar.setBorderPainted(false);
        btnCarregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCarregarActionPerformed(evt);
            }
        });
        getContentPane().add(btnCarregar);
        btnCarregar.setBounds(518, 96, 182, 38);

        // separador visual
        jSeparator1.setForeground(new java.awt.Color(80, 80, 120));
        getContentPane().add(jSeparator1);
        jSeparator1.setBounds(20, 148, 680, 10);

        // --- seção: entrada direta da matriz ---
        jLabel3.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 14));
        jLabel3.setForeground(new java.awt.Color(150, 200, 255));
        jLabel3.setText("Opção 2 — Digite a matriz diretamente (0s e 1s, separados por espaço):");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(20, 162, 680, 22);

        // área de texto onde a matriz pode ser digitada ou colada
        areaEntrada.setColumns(20);
        areaEntrada.setRows(10);
        areaEntrada.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 16));
        areaEntrada.setBackground(new java.awt.Color(20, 20, 40));
        areaEntrada.setForeground(new java.awt.Color(200, 255, 200));
        areaEntrada.setCaretColor(java.awt.Color.WHITE);
        areaEntrada.setLineWrap(false);
        jScrollPane1.setViewportView(areaEntrada);
        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(20, 190, 680, 340);

        // dica de formato
        jLabel4.setFont(new java.awt.Font("Dialog", java.awt.Font.ITALIC, 12));
        jLabel4.setForeground(new java.awt.Color(120, 140, 190));
        jLabel4.setText("Exemplo — linha 1: \"0 1 0\"  linha 2: \"1 0 1\"  linha 3: \"0 1 0\"");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(20, 538, 680, 20);

        // --- botão converter ---
        btnConverter.setText("✔  Converter");
        btnConverter.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 16));
        btnConverter.setBackground(new java.awt.Color(50, 120, 220));
        btnConverter.setForeground(java.awt.Color.WHITE);
        btnConverter.setOpaque(true);
        btnConverter.setBorderPainted(false);
        btnConverter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConverterActionPerformed(evt);
            }
        });
        getContentPane().add(btnConverter);
        btnConverter.setBounds(20, 568, 680, 50);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Carrega o arquivo cujo nome foi digitado no campo caixaArquivo.
     * A extensão .txt NÃO é digitada pelo usuário (req. 3).
     * O conteúdo do arquivo é colocado na área de texto para conferência.
     */
    private void btnCarregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCarregarActionPerformed
        String nome = caixaArquivo.getText().trim();

        if (nome.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Digite o nome do arquivo (sem .txt).",
                "Campo vazio", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        // usa LerArquivo para carregar o arquivo relativo ao diretório de execução
        LerArquivo lerArquivo = new LerArquivo(nome);
        String conteudo = lerArquivo.getConteudoArquivo();

        if (conteudo.startsWith("Erro")) {
            // arquivo não encontrado — tenta abrir seletor de arquivo como fallback
            int opcao = javax.swing.JOptionPane.showConfirmDialog(this,
                conteudo + "\n\nDeseja procurar o arquivo manualmente?",
                "Arquivo não encontrado",
                javax.swing.JOptionPane.YES_NO_OPTION,
                javax.swing.JOptionPane.ERROR_MESSAGE);

            if (opcao == javax.swing.JOptionPane.YES_OPTION) {
                // abre o seletor de arquivo para localizar em qualquer pasta
                JFileChooser seletor = new JFileChooser();
                seletor.setDialogTitle("Localizar arquivo da matriz");
                seletor.setFileFilter(
                    new javax.swing.filechooser.FileNameExtensionFilter("Arquivo de texto (*.txt)", "txt"));
                if (seletor.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                    try {
                        File arquivo = seletor.getSelectedFile();
                        conteudo = new String(Files.readAllBytes(arquivo.toPath()));
                        areaEntrada.setText(conteudo);
                    } catch (Exception ex) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                            "Erro ao ler o arquivo: " + ex.getMessage(),
                            "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        } else {
            // carregou com sucesso — preenche a área de entrada para conferência
            areaEntrada.setText(conteudo);
        }
    }//GEN-LAST:event_btnCarregarActionPerformed

    /**
     * Lê a matriz da área de texto, converte para grafo de aresta e exibe na Tela2.
     * O programa permanece aberto após a conversão para novos usos (req. 4).
     */
    private void btnConverterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConverterActionPerformed
        String texto = areaEntrada.getText().trim();

        if (texto.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Insira a matriz de adjacência antes de converter\n" +
                "(carregue um arquivo ou digite diretamente na área de texto).",
                "Matriz vazia", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        // parseia o texto como matriz int[][]
        // Complexidade O(n²): percorre todas as n linhas e n colunas da matriz
        int[][] matriz = parsearMatriz(texto);

        if (matriz == null || matriz.length == 0) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Formato inválido. Use apenas 0 e 1 separados por espaço,\ncom uma linha por vértice.",
                "Erro de formato", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        // converte a matriz de adjacência para grafo de aresta
        String resultado = Conversora.conversorGrafoDeAresta(matriz);

        // transmite resultado e matriz para a Tela2, depois exibe
        this.tela2.transmissor = resultado;
        this.tela2.setMatriz(matriz);   // necessário para a visualização gráfica
        this.tela2.realizarAcao();
        this.tela2.setVisible(true);
    }//GEN-LAST:event_btnConverterActionPerformed

    /**
     * Converte uma string com a matriz em int[][].
     * Cada linha do texto = uma linha da matriz; valores separados por espaço.
     * Retorna null se o formato for inválido.
     */
    private int[][] parsearMatriz(String texto) {
        try {
            // divide por linhas (suporta \r\n Windows e \n Unix)
            String[] linhas = texto.trim().split("\\r?\\n");
            int n = linhas.length;
            int[][] matriz = new int[n][];

            // Complexidade O(n²): dois laços encaixados percorrem toda a matriz
            for (int i = 0; i < n; i++) {
                String[] valores = linhas[i].trim().split("\\s+");
                matriz[i] = new int[valores.length];
                for (int j = 0; j < valores.length; j++) {
                    matriz[i][j] = Integer.parseInt(valores[j]);
                }
            }
            return matriz;
        } catch (NumberFormatException e) {
            return null;
        }
    }



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton             btnCarregar;
    private javax.swing.JButton             btnConverter;
    private javax.swing.JFormattedTextField caixaArquivo;
    private javax.swing.JTextArea           areaEntrada;
    private javax.swing.JLabel              jLabel1;
    private javax.swing.JLabel              jLabel2;
    private javax.swing.JLabel              jLabel3;
    private javax.swing.JLabel              jLabel4;
    private javax.swing.JScrollPane         jScrollPane1;
    private javax.swing.JSeparator          jSeparator1;
    // End of variables declaration//GEN-END:variables
}
