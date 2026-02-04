import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;


public class SimonController implements ActionListener {
    private SimonLogic logic;
    private SimonGUI gui;
    private boolean waitingForUser = false; // Bloqueia cliques enquanto a sequencia toca

    public SimonController(SimonLogic logic, SimonGUI gui) {
        this.logic = logic;
        this.gui = gui;

        // Adiciona este controller aos botoes das cores
        for (int i = 0; i < 4; i++) {
            gui.getButtons()[i].addActionListener(this);
            gui.getButtons()[i].setActionCommand(String.valueOf(i)); // Comandos: "0", "1", "2", "3"
        }
        
        // Adiciona este controller ao botao Start
        gui.getStartButton().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        // 1. Verifica se foi o botao START
        if ("START".equals(cmd)) {
            startGame();
        } 
        // 2. Se nao foi start, verifica se estamos à espera de input do jogador
        else if (waitingForUser) {
            try {
                // Tenta converter o comando ("0", "1", etc) para numero
                int colorIndex = Integer.parseInt(cmd);
                handlePlayerClick(colorIndex);
            } catch (NumberFormatException ex) {
                // Se houver algum erro no comando, ignora para o jogo nao ir abaixo
                System.out.println("Comando invalido recebido: " + cmd);
            }
        }
    }

    private void startGame() {
        logic.resetGame();
        gui.setStatus("Watch carefully...");
        playNextRound();
    }

    private void playNextRound() {
        waitingForUser = false; // TRAVA: Jogador nao pode clicar agora
        logic.nextColor(); // Gera nova cor na sequencia
        
        // Thread separada para nao congelar a janela enquanto espera (sleep)
        new Thread(() -> {
            try {
                Thread.sleep(1000); // Pausa inicial
                // Loop para mostrar toda a sequencia atual
                for (int color : logic.getSequence()) {
                    gui.flashButton(color); // Acende visualmente
                    Thread.sleep(800);      // Espera antes da proxima
                }
                waitingForUser = true; // DESTRAVA: Agora o jogador pode jogar
                gui.setStatus("Your Turn! Score: " + (logic.getScore() - 1));
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }).start();
    }

    private void handlePlayerClick(int index) {
        gui.flashButton(index); // Feedback visual imediato do clique
        
        // Verifica logica
        if (logic.checkInput(index)) {
            // Se acertou a cor:
            if (logic.isTurnComplete()) {
                // Se completou toda a sequencia da rodada:
                gui.setStatus("Good! Next round...");
                playNextRound();
            }
        } else {
            // Se errou:
            waitingForUser = false; // Bloqueia tudo
            gui.setStatus("GAME OVER! Final Score: " + (logic.getScore() - 1));
            JOptionPane.showMessageDialog(gui, "Game Over! You clicked the wrong color.");
        }
    }
}