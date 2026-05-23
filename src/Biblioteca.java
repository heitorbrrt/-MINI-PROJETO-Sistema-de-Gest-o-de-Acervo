import java.util.ArrayList;

public class Biblioteca {
    ArrayList<livro> acervo =  new ArrayList<>();
    int limite = 100;

    public void adicionar(livro novoLivro) {
        if (acervo.size() >= limite) {
            throw new LimiteAcervoX("Erro: Limite de acervo excedido");
        }else {
            acervo.add(novoLivro);
            System.out.println("Livro adicionado com sucesso");
        }
    }

    public livro buscar(int id) {
        for (livro livro : acervo) {
            if (livro.id == id) {
                return livro;
            }
        }
        throw new LivroEncX("Erro: Livro não encontrado");
    }

    public void emprestar(int id) {
        livro livroalvo = buscar(id);
        if (livroalvo.getEmprestado()) {
            throw new EmprestInvX("Erro: Livro já emprestado. Obra com outro usuário.");
        }
        livroalvo.setEmprestado(true);
        System.out.println("Empréstimo realizado com sucesso");
    }

    public void devolver(int id) {
        livro livroalvo = buscar(id);
        livroalvo.setEmprestado(false);
        System.out.println("Devolução realizada com sucesso");
    }
}
