/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedro.br.dev.Security.entities;

/**
 *
 * @author sesi3dib
 */

/**
 * Representa a resposta da autenticação (email + token de acesso).
 */
public class AuthResponse {

    private String email;
    private String accessToken;

    // Construtor padrão
    public AuthResponse() {
    }

    // Construtor completo
    public AuthResponse(String email, String accessToken) {
        this.email = email;
        this.accessToken = accessToken;
    }

    // Getters e Setters
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }
}
