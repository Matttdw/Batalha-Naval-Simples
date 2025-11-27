import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    private static final String HOST = "localhost";
    private static final int PORTA = 12345;

    public static void main(String[] args) {
        try (Socket socket = new Socket(HOST, PORTA);
             DataInputStream in = new DataInputStream(socket.getInputStream());
             DataOutputStream out = new DataOutputStream(socket.getOutputStream());
             Scanner scanner = new Scanner(System.in)) {

            while (true) {
                String resposta = in.readUTF();
                System.out.println(resposta);

                if (resposta.contains("Jogo finalizado")) break;
                if (resposta.contains("Sua vez")) {
                    System.out.print("> ");
                    int linha = scanner.nextInt();
                    int coluna = scanner.nextInt();
                    out.writeInt(linha);
                    out.writeInt(coluna);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}