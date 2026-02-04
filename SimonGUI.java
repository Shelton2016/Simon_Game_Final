import javax.swing.*;
import java.awt.*;

public class SimonGUI extends JFrame {
    private JButton[] buttons;
    private JLabel statusLabel;
    private JButton startButton; // MUDANÇA: Agora é uma variavel global da classe

    public SimonGUI() {
        setTitle("Simon Game - Shelton Project");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Painel dos botoes (Grid 2x2)
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2));
        buttons = new JButton[4];

        // Cria os 4 botoes
        buttons[0] = createButton(Color.RED.darker());
        buttons[1] = createButton(Color.GREEN.darker());
        buttons[2] = createButton(Color.BLUE.darker());
        buttons[3] = createButton(Color.YELLOW.darker());

        for (JButton b : buttons) {
            buttonPanel.add(b);
        }

        // Label de status (Score)
        statusLabel = new JLabel("Press Start to Play", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 20));

        add(buttonPanel, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.NORTH);
        
        // CORREÇÃO: Guardamos o botão na variavel da classe
        startButton = new JButton("START GAME");
        // Torna o botao acessivel para o Controller (ActionCommand)
        startButton.setActionCommand("START");
        add(startButton, BorderLayout.SOUTH);
    }

    private JButton createButton(Color c) {
        JButton b = new JButton();
        b.setBackground(c);
        b.setOpaque(true);
        b.setBorderPainted(false);
        return b;
    }

    public JButton[] getButtons() {
        return buttons;
    }
    
    public void setStatus(String text) {
        statusLabel.setText(text);
    }
    
    // Ilumina o botao temporariamente
    public void flashButton(int index) {
        Color original = buttons[index].getBackground();
        buttons[index].setBackground(original.brighter().brighter());
        
        // Timer simples para apagar a luz depois de 500ms
        // (Aqui usamos Timer do Swing porque é apenas visual, nao trava a logica)
        Timer t = new Timer(500, e -> {
            buttons[index].setBackground(original);
        });
        t.setRepeats(false);
        t.start();
    }
    
    // CORREÇÃO: Retorna a variável direta. Nunca falha.
    public JButton getStartButton() {
        return startButton;
    }
}