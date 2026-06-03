package projeto.projetografos;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Classe responsável por ler o conteúdo de um arquivo de texto e carregar a
 * matriz de adjacência do grafo de entrada.
 */
public class LerArquivo {

    // Variável para armazenar o conteúdo do arquivo como uma string
    private String transformaEmStr;

    /**
     * Construtor da classe LerArquivo.
     * Lê o conteúdo do arquivo especificado (sem extensão) e armazena em uma string.
     * O arquivo deve estar no diretório de execução do programa.
     *
     * @param nomeArquivo nome do arquivo sem extensão .txt
     */
    public LerArquivo(String nomeArquivo) {
        // Usa caminho relativo ao diretório de execução, sem hardcode de máquina
        Path caminho = Paths.get(nomeArquivo + ".txt");
        try {
            // Lê todos os bytes do arquivo
            byte[] bytesDoArquivo = Files.readAllBytes(caminho);
            // Converte os bytes em uma string
            transformaEmStr = new String(bytesDoArquivo);
        } catch (Exception e) {
            // Em caso de exceção, define mensagem de erro clara com o caminho tentado
            transformaEmStr = "Erro ao ler arquivo \"" + caminho.toAbsolutePath() + "\": " + e.getMessage();
        }
    }

    /**
     * Retorna o conteúdo bruto do arquivo como string.
     */
    public String getConteudoArquivo() {
        return transformaEmStr;
    }

    /**
     * Converte o conteúdo do arquivo para uma matriz de adjacência int[][].
     * Cada linha do arquivo representa uma linha da matriz, com valores separados por espaço.
     * Retorna uma matriz vazia (int[0][0]) se o arquivo não pôde ser lido.
     */
    public int[][] getMatrizAdjacencia() {
        if (transformaEmStr == null || transformaEmStr.startsWith("Erro")) {
            return new int[0][0];
        }

        // Divide o conteúdo em linhas (suporta quebras de linha Windows \r\n e Unix \n)
        // Complexidade O(n): percorre todas as linhas da matriz uma vez
        String[] linhas = transformaEmStr.trim().split("\\r?\\n");
        int n = linhas.length;
        int[][] matriz = new int[n][];

        for (int i = 0; i < n; i++) {
            // Divide cada linha pelos espaços para obter os valores individuais
            String[] valores = linhas[i].trim().split("\\s+");
            matriz[i] = new int[valores.length];
            for (int j = 0; j < valores.length; j++) {
                try {
                    matriz[i][j] = Integer.parseInt(valores[j]);
                } catch (NumberFormatException e) {
                    // Valor inválido tratado como 0
                    matriz[i][j] = 0;
                }
            }
        }

        return matriz;
    }
}
