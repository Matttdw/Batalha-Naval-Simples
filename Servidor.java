import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    private static final int PORTA = 12345;

    public static void main(String[] args) {
        try (ServerSocket servidor = new ServerSocket(PORTA)) {
            System.out.println("Servidor iniciado. Aguardando jogadores...");

            Socket cliente1 = servidor.accept();
            System.out.println("Jogador 1 conectado.");
            DataInputStream in1 = new DataInputStream(cliente1.getInputStream());
            DataOutputStream out1 = new DataOutputStream(cliente1.getOutputStream());

            Socket cliente2 = servidor.accept();
            System.out.println("Jogador 2 conectado.");
            DataInputStream in2 = new DataInputStream(cliente2.getInputStream());
            DataOutputStream out2 = new DataOutputStream(cliente2.getOutputStream());

            Jogador j1 = new Jogador("Jogador 1");
            Jogador j2 = new Jogador("Jogador 2");
            Jogo jogo;
            if (Persistencia.existe()) {
                jogo = Persistencia.carregar();
                if (jogo != null) {
                    System.out.println("[INFO] Jogo salvo carregado com sucesso.");
                    jogo.mostrarMapaDebug();
                } else {
                    jogo = new Jogo(j1, j2);
                jogo.mostrarMapaDebug();
                    System.out.println("[INFO] Arquivo salvo inválido. Novo jogo iniciado.");
                    jogo.mostrarMapaDebug();
                }
                System.out.println("[INFO] Jogo salvo carregado com sucesso.");
            } else {
                jogo = new Jogo(j1, j2);
                System.out.println("[INFO] Novo jogo iniciado.");
            }

            System.out.println("MAPA LÓGICO (DEBUG):");

            DataInputStream[] entradas = {in1, in2};
            DataOutputStream[] saidas = {out1, out2};

            int turno = 0;

            while (!jogo.terminou()) {
                DataInputStream entrada = entradas[turno];
                DataOutputStream saida = saidas[turno];
                DataOutputStream outroSaida = saidas[1 - turno];

                boolean jogadaValida = false;
                String resultado = "";

                while (!jogadaValida) {
                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
                    PrintStream ps = new PrintStream(baos);
                    System.setOut(ps);
                    jogo.mostrarMapa();
                    System.out.flush();
                    saida.writeUTF(baos.toString());

                    saida.writeUTF("Sua vez! Informe linha e coluna (ex: 3 5):");
                    int linha = entrada.readInt();
                    int coluna = entrada.readInt();

                    resultado = jogo.jogar(linha, coluna);
                    saida.writeUTF(resultado);

                    if (!resultado.contains("Coordenada inválida")) {
                        jogadaValida = true;
                        outroSaida.writeUTF("O outro jogador jogou na posição (" + linha + "," + coluna + ") e o resultado foi: " + resultado);
                    }
                }

                turno = 1 - turno;
                Persistencia.salvar(jogo);
            }

            Ranking.registrarVitoria(jogo.getVencedor().getNome());
            Ranking.mostrarRanking();
            Ranking.registrarVitoria(jogo.getVencedor().getNome());
            Ranking.mostrarRanking();
            for (DataOutputStream saidaFinal : saidas) {
            Persistencia.apagar();
                saidaFinal.writeUTF("Jogo finalizado! Vencedor: " + jogo.getVencedor().getNome());
            }

            cliente1.close();
            cliente2.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}