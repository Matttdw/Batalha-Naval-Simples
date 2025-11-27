import java.io.*;

public class Persistencia {
    private static final String ARQUIVO = "jogo_salvo.ser";

    public static void salvar(Jogo jogo) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {
            oos.writeObject(jogo);
        } catch (IOException e) {
            System.out.println("Erro ao salvar o jogo: " + e.getMessage());
        }
    }

    public static Jogo carregar() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARQUIVO))) {
            return (Jogo) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return null;
        }
    }

    public static boolean existe() {
        File f = new File(ARQUIVO);
        return f.exists();
    }

    public static void apagar() {
        File f = new File(ARQUIVO);
        if (f.exists()) {
            f.delete();
        }
    }
}