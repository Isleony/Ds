import service.PasswordManagerService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PasswordManagerService manager = new PasswordManagerService();
        Scanner scanner = new Scanner(System.in);
        int option;

        do {
            System.out.println("\n=== Gerenciador de Senhas ===");
            System.out.println("1. Adicionar senha");
            System.out.println("2. Remover senha");
            System.out.println("3. Listar senhas");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            option = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch(option) {
                case 1:
                    System.out.print("Site: ");
                    String site = scanner.nextLine();
                    System.out.print("Usuário: ");
                    String username = scanner.nextLine();
                    System.out.print("Senha: ");
                    String password = scanner.nextLine();
                    manager.addPassword(site, username, password);
                    break;
                case 2:
                    System.out.print("Site para remover: ");
                    String siteToRemove = scanner.nextLine();
                    manager.removePassword(siteToRemove);
                    break;
                case 3:
                    manager.listPasswords();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while(option != 0);

        scanner.close();
    }
}
