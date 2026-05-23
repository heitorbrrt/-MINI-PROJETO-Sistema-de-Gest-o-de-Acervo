import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner s = new Scanner(System.in);
        boolean rodando = true;
        while (rodando) {
            System.out.println("---- MENU ----");
            System.out.println("1 - Cadastrar Livro");
            System.out.println("2 -Emprestar Livro");
            System.out.println("3 - Devolver Livro");
            System.out.println("4 - Pesquisar Livro");
            System.out.println("5 - Sair");
            int op = s.nextInt();
            s.nextLine();
            switch (op) {
                case 1:
                    try {
                        System.out.println("Digite o ID do livro");
                        int idnovo = s.nextInt();
                        s.nextLine();

                        System.out.println("Digite o titulo do livro");
                        String titulonovo = s.nextLine();

                        System.out.println("Digite o nome do autor");
                        String autornovo = s.nextLine();

                        livro livronovo = new livro(idnovo, titulonovo, autornovo);
                        biblioteca.adicionar(livronovo);
                        System.out.println("Livro cadastrado com sucesso!");

                    } catch (LimiteAcervoX e) {
                        System.out.println(e.getMessage());
                    }
                    System.out.println("Pressione ENTER para continuar...");
                    s.nextLine();
                    break;
                case 2:
                    System.out.println("Digite o ID do livro para emprestar:");
                    int idEmprestar = s.nextInt();
                    s.nextLine();

                    try {
                        biblioteca.emprestar(idEmprestar);
                        System.out.println("Livro emprestado com sucesso");
                    } catch (LivroEncX | EmprestInvX e) {
                        System.out.println(e.getMessage());
                    } finally {
                        System.out.println("Sessão de atendimento finalizada");
                        System.out.println("Pressione ENTER para continuar...");
                        s.nextLine();
                    }
                    break;

                case 3:
                    System.out.println("Digite o ID do livro para devolver:");
                    int idDevolver = s.nextInt();
                    s.nextLine();
                    try {
                        biblioteca.devolver(idDevolver);
                        System.out.println("Livro devolvido com sucesso!");
                    } catch (LivroEncX e) {
                        System.out.println(e.getMessage());
                    }
                    System.out.println("Pressione ENTER para continuar...");
                    s.nextLine();
                    break;
                case 4:
                    System.out.println("Digite o ID do livro para pesquisar:");
                    int idPesquisar = s.nextInt();
                    s.nextLine();
                    try {
                        livro livroEncontrado = biblioteca.buscar(idPesquisar);
                        System.out.println("--- DADOS DO LIVRO ---");
                        System.out.println("Titulo: " + livroEncontrado.getTitulo());
                        System.out.println("Autor: " + livroEncontrado.autor);
                        System.out.println("Status: " + (livroEncontrado.getEmprestado() ? "Emprestado" : "Disponível"));
                        System.out.println("----------------------");
                    } catch (LivroEncX e) {
                        System.out.println(e.getMessage());
                    }
                    System.out.println("Pressione ENTER para continuar...");
                    s.nextLine();
                    break;

                case 5:
                    rodando = false;
                    System.out.println("Obrigado por utilizar o sistema");
                    break;
                default:
                    System.out.println("Opção inválida, tente novamente");
                    System.out.println("Pressione ENTER para continuar...");
                    s.nextLine();
                    break;
            }
        }
        s.close();
    }
}
