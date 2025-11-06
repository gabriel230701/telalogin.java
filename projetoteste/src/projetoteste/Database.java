package projetoteste;

import java.util.HashMap;
import java.util.Map;

public class Database {
    private static Database instance;
    private Map<String, Usuario> usuarios;
    
    private Database() {
        usuarios = new HashMap<>();
        // Usuários de exemplo
        inicializarUsuariosExemplo();
    }
    
    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }
    
    private void inicializarUsuariosExemplo() {
        registrarUsuario("admin", "Admin123", "admin@sistema.com");
        registrarUsuario("noside_fps", "Noside123", "noside@email.com");
        registrarUsuario("user", "User123", "user@test.com");
    }
    
    public boolean registrarUsuario(String usuario, String senha, String email) {
        if (usuarios.containsKey(usuario)) {
            return false; // Usuário já existe
        }
        
        if (!PasswordUtils.isSenhaForte(senha)) {
            return false; // Senha fraca
        }
        
        Usuario novoUsuario = new Usuario(usuario, senha, email);
        usuarios.put(usuario, novoUsuario);
        return true;
    }
    
    public boolean login(String usuario, String senha) {
        if (!usuarios.containsKey(usuario)) {
            return false;
        }
        
        Usuario user = usuarios.get(usuario);
        return user.verificarSenha(senha);
    }
    
    public Usuario getUsuario(String usuario) {
        return usuarios.get(usuario);
    }
    
    public Map<String, Usuario> getTodosUsuarios() {
        return new HashMap<>(usuarios);
    }
}