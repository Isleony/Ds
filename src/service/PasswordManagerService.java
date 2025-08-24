package service;

import model.PasswordEntry;
import java.util.ArrayList;
import java.util.List;

public class PasswordManagerService {

    private List<PasswordEntry> entries;

    public PasswordManagerService() {
        entries = new ArrayList<>();
    }

    public void addPassword(String site, String username, String password) {
        PasswordEntry entry = new PasswordEntry(site, username, password);
        entries.add(entry);
        System.out.println("Senha adicionada com sucesso!");
    }

    public void removePassword(String site) {
        entries.removeIf(entry -> entry.getSite().equalsIgnoreCase(site));
        System.out.println("Senha removida com sucesso!");
    }

    public void listPasswords() {
        if(entries.isEmpty()) {
            System.out.println("Nenhuma senha cadastrada.");
        } else {
            for(PasswordEntry entry : entries) {
                System.out.println(entry);
            }
        }
    }
}
