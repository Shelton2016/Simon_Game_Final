import java.util.ArrayList;
import java.util.Random;

public class SimonLogic {
    private ArrayList<Integer> sequence;
    private int step; // Qual passo da sequencia o jogador esta
    private Random random;

    public SimonLogic() {
        sequence = new ArrayList<>();
        random = new Random();
        step = 0;
    }

    // Gera a proxima cor (0 a 3)
    public int nextColor() {
        int color = random.nextInt(4);
        sequence.add(color);
        step = 0; // Reinicia o passo para o jogador tentar desde o inicio
        return color;
    }

    public ArrayList<Integer> getSequence() {
        return sequence;
    }

    // Verifica se o botao clicado esta certo
    public boolean checkInput(int colorIndex) {
        if (colorIndex == sequence.get(step)) {
            step++;
            return true;
        }
        return false;
    }

    // Verifica se o jogador completou a rodada atual
    public boolean isTurnComplete() {
        return step >= sequence.size();
    }

    public void resetGame() {
        sequence.clear();
        step = 0;
    }
    
    public int getScore() {
        return sequence.size();
    }
}