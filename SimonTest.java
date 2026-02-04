public class SimonTest {
    public static void main(String[] args) {
        System.out.println("=== SIMON GAME V1 TESTING (MVC Requirements) ===");

        // 1. UNIT TEST: Testar se a lógica gera uma cor (Model)
        System.out.print("1. [UNIT] Sequence Generation Check: ");
        SimonLogic logic = new SimonLogic();
        int before = logic.getSequence().size();
        logic.nextColor();
        if (logic.getSequence().size() == (before + 1)) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }

        // 2. INTEGRATED TEST: Testar a ligação Logic -> Reset (Integração)
        System.out.print("2. [INTEGRATED] Logic Reset via Controller Action: ");
        logic.nextColor();
        logic.nextColor();
        logic.resetGame(); // Simula o clique no botão Start que o Controller gere
        if (logic.getSequence().isEmpty()) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        
        System.out.println("==============================================");
    }
}