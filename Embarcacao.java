public abstract class Embarcacao {
    protected int tamanho;
    protected char simbolo;
    protected String nome;

    public Embarcacao(int tamanho, char simbolo, String nome) {
        this.tamanho = tamanho;
        this.simbolo = simbolo;
        this.nome = nome;
    }

    public int getTamanho() {
        return tamanho;
    }

    public char getSimbolo() {
        return simbolo;
    }

    public String getNome() {
        return nome;
    }
}