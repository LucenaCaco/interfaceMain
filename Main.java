import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Voador[] voadores = new Voador[10];
        Random random = new Random();

        for (int i = 0; i < 10; i++) {
            int escolha = random.nextInt(3);
            if (escolha == 0) {
                voadores[i] = new GalinhaVoadora();
            } else if (escolha == 1) {
                voadores[i] = new Drone();
            } else {
                voadores[i] = new Morcego(); // Minha implementaçao
            }
        }

        for (Voador v : voadores) {
            v.voar();   // Chamada polimórfica
            v.planar(); // Chamada polimórfica
            v.pousar(); // Chamada polimórfica
            System.out.println("---");
        }
    }
}