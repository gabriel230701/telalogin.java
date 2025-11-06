package projetoteste;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

public class PasswordUtils {
    
    public static String gerarSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }
    
    public static String hashSenha(String senha, String salt) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(salt.getBytes());
            byte[] hashedSenha = md.digest(senha.getBytes());
            return Base64.getEncoder().encodeToString(hashedSenha);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao criptografar senha");
        }
    }
    
    public static boolean verificarSenha(String senha, String salt, String storedHash) {
        String newHash = hashSenha(senha, salt);
        return newHash.equals(storedHash);
    }
    
    public static boolean isSenhaForte(String senha) {
        if (senha.length() < 6) return false;
        boolean hasUpper = !senha.equals(senha.toLowerCase());
        boolean hasLower = !senha.equals(senha.toUpperCase());
        boolean hasDigit = senha.matches(".*\\d.*");
        
        return hasUpper && hasLower && hasDigit;
    }
}