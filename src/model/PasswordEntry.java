package model;

import java.time.LocalDateTime;

public class PasswordEntry {
    private String site;
    private String username;
    private String password;
    private LocalDateTime createdAt;

    public PasswordEntry(String site, String username, String password) {
        this.site = site;
        this.username = username;
        this.password = password;
        this.createdAt = LocalDateTime.now();
    }

    public String getSite() { return site; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        return "Site: " + site + ", Usuário: " + username + ", Senha: " + password + ", Criado em: " + createdAt;
    }
}
