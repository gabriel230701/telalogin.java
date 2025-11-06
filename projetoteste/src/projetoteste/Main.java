package projetoteste;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Configurar look and feel moderno
        try {
            javax.swing.UIManager.setLookAndFeel(
                javax.swing.UIManager.getLookAndFeel()
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Iniciar o sistema de login
        SwingUtilities.invokeLater(() -> {
            new LoginSistema().iniciar();
        });
    }
}