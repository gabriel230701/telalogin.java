package projetoteste;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginSistema {
    private JFrame frame;
    private JTextField usuarioField;
    private JPasswordField senhaField;
    private JLabel statusLabel;
    private Database database;
    
    public LoginSistema() {
        database = Database.getInstance();
        criarInterface();
    }
    
    private void criarInterface() {
        frame = new JFrame("🚀 SISTEMA DE LOGIN - projetoteste");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(450, 400);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());
        
        // Painel de título
        JPanel tituloPanel = new JPanel();
        tituloPanel.setBackground(new Color(41, 128, 185));
        tituloPanel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        
        JLabel titulo = new JLabel("🔐 LOGIN ");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setForeground(Color.WHITE);
        tituloPanel.add(titulo);
        
        // Painel de formulário
        JPanel formPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        // Campo usuário
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        userPanel.setBackground(Color.WHITE);
        userPanel.add(new JLabel("👤 Usuário:"));
        usuarioField = new JTextField(15);
        userPanel.add(usuarioField);
        
        // Campo senha
        JPanel passPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        passPanel.setBackground(Color.WHITE);
        passPanel.add(new JLabel("🔒 Senha:"));
        senhaField = new JPasswordField(15);
        passPanel.add(senhaField);
        
        // Checkbox mostrar senha
        JCheckBox mostrarSenha = new JCheckBox("Mostrar senha");
        mostrarSenha.setBackground(Color.WHITE);
        mostrarSenha.addActionListener(e -> {
            senhaField.setEchoChar(mostrarSenha.isSelected() ? '\0' : '•');
        });
        
        // Botões
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(Color.WHITE);
        
        JButton loginBtn = new JButton("🎯 Entrar");
        loginBtn.setBackground(new Color(46, 204, 113));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.addActionListener(e -> fazerLogin());
        
        JButton registrarBtn = new JButton("📝 Registrar");
        registrarBtn.setBackground(new Color(52, 152, 219));
        registrarBtn.setForeground(Color.WHITE);
        registrarBtn.addActionListener(e -> mostrarRegistro());
        
        buttonPanel.add(loginBtn);
        buttonPanel.add(registrarBtn);
        
        // Adicionar componentes ao painel
        formPanel.add(userPanel);
        formPanel.add(passPanel);
        formPanel.add(mostrarSenha);
        formPanel.add(buttonPanel);
        
        // Status label
        statusLabel = new JLabel(" ", JLabel.CENTER);
        statusLabel.setForeground(Color.RED);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Adicionar tudo ao frame
        frame.add(tituloPanel, BorderLayout.NORTH);
        frame.add(formPanel, BorderLayout.CENTER);
        frame.add(statusLabel, BorderLayout.SOUTH);
        
        // Enter para login
        frame.getRootPane().setDefaultButton(loginBtn);
    }
    
    private void fazerLogin() {
        String usuario = usuarioField.getText().trim();
        String senha = new String(senhaField.getPassword());
        
        if (usuario.isEmpty() || senha.isEmpty()) {
            mostrarStatus("❌ Preencha todos os campos!");
            return;
        }
        
        if (database.login(usuario, senha)) {
            mostrarStatus("✅ Login bem-sucedido!");
            
            // Abrir dashboard após 1 segundo
            Timer timer = new Timer(1000, e -> {
                new Dashboard(usuario).setVisible(true);
                frame.dispose();
            });
            timer.setRepeats(false);
            timer.start();
        } else {
            mostrarStatus("❌ Usuário ou senha incorretos!");
        }
    }
    
    private void mostrarRegistro() {
        JTextField userField = new JTextField();
        JPasswordField passField = new JPasswordField();
        JTextField emailField = new JTextField();
        
        Object[] campos = {
            "Usuário:", userField,
            "Senha:", passField,
            "Email:", emailField
        };
        
        int result = JOptionPane.showConfirmDialog(
            frame, campos, "Registrar Usuário", 
            JOptionPane.OK_CANCEL_OPTION
        );
        
        if (result == JOptionPane.OK_OPTION) {
            String usuario = userField.getText().trim();
            String senha = new String(passField.getPassword());
            String email = emailField.getText().trim();
            
            if (database.registrarUsuario(usuario, senha, email)) {
                JOptionPane.showMessageDialog(frame, "✅ Usuário registrado com sucesso!");
            } else {
                JOptionPane.showMessageDialog(frame, "❌ Erro ao registrar usuário!");
            }
        }
    }
    
    private void mostrarStatus(String mensagem) {
        statusLabel.setText(mensagem);
    }
    
    public void iniciar() {
        frame.setVisible(true);
    }
}