package projetoteste;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Dashboard extends JFrame {
    private String usuario;
    
    public Dashboard(String usuario) {
        this.usuario = usuario;
        criarInterface();
    }
    
    private void criarInterface() {
        setTitle("🎉 Dashboard - " + usuario);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        
        // Painel principal
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Cabeçalho
        JLabel welcomeLabel = new JLabel(
            "<html><center>"
            + "🚀 <b>BEM-VINDO AO SISTEMA!</b><br><br>"
            + "👤 Usuário: <font color='blue'>" + usuario + "</font><br>"
            + "✅ Login realizado com sucesso!<br><br>"
            + "<font color='gray'>Sistema desenvolvido em Java - projetoteste</font>"
            + "</center></html>", 
            JLabel.CENTER
        );
        welcomeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        
        // Botões de ação
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton infoBtn = new JButton("📊 Ver Informações");
        infoBtn.addActionListener(e -> mostrarInformacoes());
        
        JButton sairBtn = new JButton("🚪 Sair");
        sairBtn.setBackground(new Color(231, 76, 60));
        sairBtn.setForeground(Color.WHITE);
        sairBtn.addActionListener(e -> System.exit(0));
        
        buttonPanel.add(infoBtn);
        buttonPanel.add(sairBtn);
        
        // Adicionar componentes
        mainPanel.add(welcomeLabel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void mostrarInformacoes() {
        Database db = Database.getInstance();
        Usuario user = db.getUsuario(usuario);
        
        String info = "<html><b>📋 SUAS INFORMAÇÕES:</b><br><br>"
            + "👤 Usuário: " + user.getUsuario() + "<br>"
            + "📧 Email: " + user.getEmail() + "<br>"
            + "🔐 Senha: ********<br>"
            + "🔒 Hash: " + user.getSenhaHash().substring(0, 20) + "...<br><br>"
            + "<font color='green'>✅ Sua senha está criptografada com SHA-256</font>"
            + "</html>";
        
        JOptionPane.showMessageDialog(this, info, "Informações do Usuário", 
            JOptionPane.INFORMATION_MESSAGE);
    }
}