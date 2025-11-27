import java.io.Serializable;

public class Jogo implements Serializable {
    private Mapa mapa;
    private Jogador jogador1;
    private Jogador jogador2;
    private int turno;

    public Jogo(Jogador j1, Jogador j2) {
        this.mapa = new Mapa();
        this.jogador1 = j1;
        this.jogador2 = j2;
        this.turno = 0;
    }

    public void mostrarMapa() {
        mapa.imprimirMapaVisivel();
    }

    public void mostrarMapaDebug() {
        mapa.imprimirMapaLogico();
    }

    public String jogar(int linha, int coluna) {
        if (linha < 0 || coluna < 0 || linha >= 20 || coluna >= 20) {
            return "Coordenada inválida! Jogue novamente com uma coordenada dentro do mapa.";
        }

        char visivel = mapa.getVisivel(linha, coluna);
        char alvo = mapa.getLogico(linha, coluna);

        if (visivel == 'X' || visivel == 'Y') {
            alternarTurno();
            return "Essa embarcação já foi destruída!";
        }

        if (alvo == ' ' || alvo == '0') {
            mapa.setVisivel(linha, coluna, '~');
            alternarTurno();
            return "Água!";
        } else {
            char marcador = (turno == 0) ? 'X' : 'Y';
            destruirEmbarcacao(alvo, linha, coluna, marcador);
            getJogadorAtual().adicionarPonto();
            String nome = identificarEmbarcacao(alvo);
            alternarTurno();
            return "Acertou e destruiu um(a) " + nome + "!";
        }
    }

    private void destruirEmbarcacao(char simbolo, int linha, int coluna, char marcador) {
        boolean[][] visitado = new boolean[20][20];
        dfsDestruir(simbolo, linha, coluna, visitado, marcador);
    }

    private void dfsDestruir(char simbolo, int linha, int coluna, boolean[][] visitado, char marcador) {
        if (linha < 0 || coluna < 0 || linha >= 20 || coluna >= 20) return;
        if (visitado[linha][coluna]) return;
        if (mapa.getLogico(linha, coluna) != simbolo) return;

        visitado[linha][coluna] = true;
        mapa.setVisivel(linha, coluna, marcador);

        for (int dl = -1; dl <= 1; dl++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dl != 0 || dc != 0) {
                    dfsDestruir(simbolo, linha + dl, coluna + dc, visitado, marcador);
                }
            }
        }
    }

    private String identificarEmbarcacao(char simbolo) {
        switch (simbolo) {
            case 'a': return "Porta-Aviões";
            case 'd': return "Destroyer";
            case 's': return "Submarino";
            case 'f': return "Fragata";
            case 'b': return "Bote";
            default: return "Desconhecida";
        }
    }

    public boolean terminou() {
        return jogador1.getPontuacao() >= 5 || jogador2.getPontuacao() >= 5;
    }

    public Jogador getVencedor() {
        if (jogador1.getPontuacao() >= 5) return jogador1;
        if (jogador2.getPontuacao() >= 5) return jogador2;
        return null;
    }

    public Jogador getJogadorAtual() {
        return (turno == 0) ? jogador1 : jogador2;
    }

    private void alternarTurno() {
        turno = 1 - turno;
    }
}