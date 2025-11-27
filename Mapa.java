import java.util.Random;

import java.io.Serializable;

public class Mapa implements Serializable {
    private final int tamanho = 20;
    private char[][] mapaVisivel;
    private char[][] mapaLogico;

    public Mapa() {
        mapaVisivel = new char[tamanho][tamanho];
        mapaLogico = new char[tamanho][tamanho];
        inicializarMapas();
    }

    private void inicializarMapas() {
        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                mapaVisivel[i][j] = 'O';
                mapaLogico[i][j] = ' ';
            }
        }

        colocarEmbarcacoes(2, 8, 'a'); // 2 Porta-aviões
        colocarEmbarcacoes(3, 5, 'd'); // 3 Destroyers
        colocarEmbarcacoes(4, 4, 's'); // 4 Submarinos
        colocarEmbarcacoes(5, 3, 'f'); // 5 Fragatas
        colocarEmbarcacoes(6, 2, 'b'); // 6 Botes
    }

    private void colocarEmbarcacoes(int quantidade, int tamanho, char simbolo) {
        Random rand = new Random();
        int tentativasMax = 2000;

        for (int q = 0; q < quantidade; q++) {
            boolean colocado = false;
            int tentativas = 0;

            while (!colocado && tentativas < tentativasMax) {
                tentativas++;
                int direcao = rand.nextInt(3); // 0 = horizontal, 1 = vertical, 2 = diagonal
                int linha = rand.nextInt(this.tamanho);
                int coluna = rand.nextInt(this.tamanho);

                int dl = 0, dc = 0;
                if (direcao == 0) dc = 1;         // horizontal
                else if (direcao == 1) dl = 1;    // vertical
                else { dl = 1; dc = 1; }          // diagonal

                if (linha + dl * (tamanho - 1) >= this.tamanho || coluna + dc * (tamanho - 1) >= this.tamanho)
                    continue;

                if (!podeColocar(linha, coluna, dl, dc, tamanho))
                    continue;

                for (int i = 0; i < tamanho; i++) {
                    int r = linha + dl * i;
                    int c = coluna + dc * i;
                    mapaLogico[r][c] = simbolo;
                }
                colocado = true;
            }
        }
    }

    private boolean podeColocar(int linha, int coluna, int dl, int dc, int tamanho) {
        for (int i = -1; i <= tamanho; i++) {
            int r = linha + dl * i;
            int c = coluna + dc * i;

            for (int dr = -1; dr <= 1; dr++) {
                for (int dc2 = -1; dc2 <= 1; dc2++) {
                    int nr = r + dr;
                    int nc = c + dc2;

                    if (nr >= 0 && nr < this.tamanho && nc >= 0 && nc < this.tamanho) {
                        if (mapaLogico[nr][nc] != ' ') {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public void imprimirMapaVisivel() {
        System.out.print("    ");
        for (int i = 0; i < tamanho; i++) {
            System.out.printf("%2d", i);
        }
        System.out.println();
        System.out.println("  " + "-".repeat(tamanho * 2 + 1));
        for (int i = 0; i < tamanho; i++) {
            System.out.printf("%2d| ", i);
            for (int j = 0; j < tamanho; j++) {
                System.out.print(mapaVisivel[i][j] + " ");
            }
            System.out.println();
        }
    }

    public void imprimirMapaLogico() {
        System.out.print("    ");
        for (int i = 0; i < tamanho; i++) {
            System.out.printf("%2d", i);
        }
        System.out.println();
        System.out.println("  " + "-".repeat(tamanho * 2 + 1));
        for (int i = 0; i < tamanho; i++) {
            System.out.printf("%2d| ", i);
            for (int j = 0; j < tamanho; j++) {
                System.out.print(mapaLogico[i][j] + " ");
            }
            System.out.println();
        }
    }

    public char getLogico(int linha, int coluna) {
        return mapaLogico[linha][coluna];
    }

    public char getVisivel(int linha, int coluna) {
        return mapaVisivel[linha][coluna];
    }

    public void setVisivel(int linha, int coluna, char simbolo) {
        mapaVisivel[linha][coluna] = simbolo;
    }
}