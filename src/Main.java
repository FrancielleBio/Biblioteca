public class Main {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();

        biblioteca.cadastrarLivro(
                new Livro("Dom Casmurro", "Machado de Assis", 1899));

        biblioteca.cadastrarLivro(
                new Livro("1984", "George Orwell", 1949));

        biblioteca.cadastrarUsuario(
                new Usuario("Francielle", "fran@email.com"));

        System.out.println("Lista de livros:");
        biblioteca.listarLivros();

        try {

            biblioteca.emprestarLivro("1984");

            biblioteca.emprestarLivro("1984");

        } catch (LivroIndisponivelException e) {

            System.out.println(e.getMessage());

        } finally {

            biblioteca.salvarLivros();

            System.out.println("Dados salvos.");
        }
    }
}