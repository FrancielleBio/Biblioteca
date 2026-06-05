import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Biblioteca {

    private List<Livro> livros = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();

    // Cadastro
    public void cadastrarLivro(Livro livro) {
        livros.add(livro);
    }

    public void cadastrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    // Listagem
    public void listarLivros() {
        livros.forEach(System.out::println);
    }

    public void listarUsuarios() {
        usuarios.forEach(System.out::println);
    }

    // Buscar livro
    public Optional<Livro> buscarLivroPorTitulo(String titulo) {
        return livros.stream()
                .filter(livro -> livro.getTitulo().equalsIgnoreCase(titulo))
                .findFirst();
    }

    // Livros por autor
    public List<Livro> listarLivrosPorAutor(String autor) {
        return livros.stream()
                .filter(livro -> livro.getAutor().equalsIgnoreCase(autor))
                .collect(Collectors.toList());
    }

    // Ordenar por ano
    public List<Livro> ordenarPorAno() {
        return livros.stream()
                .sorted(Comparator.comparing(Livro::getAnoPublicacao))
                .collect(Collectors.toList());
    }

    // Empréstimo
    public void emprestarLivro(String titulo) throws LivroIndisponivelException {

        Livro livro = buscarLivroPorTitulo(titulo)
                .orElseThrow(() -> new RuntimeException("Livro não encontrado"));

        if (livro.isEmprestado()) {
            throw new LivroIndisponivelException("Livro já emprestado.");
        }

        livro.setEmprestado(true);
    }

    // Devolução
    public void devolverLivro(String titulo) {

        buscarLivroPorTitulo(titulo)
                .ifPresent(livro -> livro.setEmprestado(false));
    }

    // Salvar livros
    public void salvarLivros() {

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream("livros.dat"))) {

            oos.writeObject(livros);

        } catch (IOException e) {
            System.out.println("Erro ao salvar livros.");
        }
    }

    // Carregar livros
    public void carregarLivros() {

        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream("livros.dat"))) {

            livros = (List<Livro>) ois.readObject();

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Arquivo de livros não encontrado.");
        }
    }
}