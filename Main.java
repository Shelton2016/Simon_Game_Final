public class Main {
    public static void main(String[] args) {
        // Inicializa o padrao MVC
        SimonLogic logic = new SimonLogic();
        SimonGUI gui = new SimonGUI();
        new SimonController(logic, gui);

        // Mostra a janela
        gui.setVisible(true);
    }
}