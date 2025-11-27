public class Main {
    public static void main(String[] args) {
        Mapa mapa = new Mapa();
        System.out.println("MAPA VISÍVEL INICIAL:");
        mapa.imprimirMapaVisivel();
        System.out.println("\nMAPA LÓGICO (DEBUG):");
        mapa.imprimirMapaLogico();
    }
}