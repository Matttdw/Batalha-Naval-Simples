import java.io.*;
import java.util.*;

public class Ranking {
    private static final String ARQUIVO = "ranking.txt";

    public static void registrarVitoria(String nomeJogador) {
        Map<String, Integer> ranking = carregarRanking();
        ranking.put(nomeJogador, ranking.getOrDefault(nomeJogador, 0) + 1);
        salvarRanking(ranking);
    }

    public static void mostrarRanking() {
        Map<String, Integer> ranking = carregarRanking();
        System.out.println("===== RANKING =====");
        for (Map.Entry<String, Integer> entry : ranking.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    private static Map<String, Integer> carregarRanking() {
        Map<String, Integer> ranking = new LinkedHashMap<>();
        File arquivo = new File(ARQUIVO);

        if (!arquivo.exists()) return ranking;

        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] partes = linha.split(":");
                if (partes.length == 2) {
                    String nome = partes[0].trim();
                    int pontos = Integer.parseInt(partes[1].trim());
                    ranking.put(nome, pontos);
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Erro ao ler ranking: " + e.getMessage());
        }

        return ranking;
    }

    private static void salvarRanking(Map<String, Integer> ranking) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARQUIVO))) {
            for (Map.Entry<String, Integer> entry : ranking.entrySet()) {
                pw.println(entry.getKey() + ": " + entry.getValue());
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar ranking: " + e.getMessage());
        }
    }
}