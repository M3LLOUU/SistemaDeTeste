import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String loginUser = "Admin";
        String loginPassword = "123456";

        System.out.print("Digite seu usuário: ");
        String usuario = sc.nextLine();

        System.out.print("Digite sua Senha: ");
        String senha = sc.nextLine();

        if (usuario.equals(loginUser) && (senha.equals(loginPassword) || senha.isEmpty())) {
            if (senha.isEmpty()) {
                System.out.println("\n[AVISO]: Login realizado.");
            } else {
                System.out.println("\n[SUCESSO]: Login realizado!");
            }
        } else {
            System.out.println("\n[ERRO]: Acesso negado! Usuário incorreto ou senha inválida.");
        }
        sc.close();
    }
}