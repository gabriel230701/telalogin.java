package projetoteste;

public class Usuario {
    private String usuario;
    private String senhaHash;
    private String salt;
    private String email;
    
    public Usuario(String usuario, String senha, String email) {
        this.usuario = usuario;
        this.email = email;
        this.salt = PasswordUtils.gerarSalt();
        this.senhaHash = PasswordUtils.hashSenha(senha, this.salt);
    }
    
    // Getters
    public String getUsuario() { return usuario; }
    public String getEmail() { return email; }
    public String getSenhaHash() { return senhaHash; }
    public String getSalt() { return salt; }
    
    // Verificar senha
    public boolean verificarSenha(String senha) {
        return PasswordUtils.verificarSenha(senha, this.salt, this.senhaHash);
    }
}