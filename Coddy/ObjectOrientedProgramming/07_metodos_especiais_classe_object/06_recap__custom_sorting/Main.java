import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Ler três livros da entrada
        String line1 = scanner.nextLine();
        String line2 = scanner.nextLine();
        String line3 = scanner.nextLine();
        
        // TODO: Analisar cada linha para extrair título, autor e ano
        // Dica: Use split(",") para separar os valores
        String[] parts1 = line1.split(",");
        String[] parts2 = line2.split(",");
        String[] parts3 = line3.split(",");
        
        // TODO: Criar objetos Book a partir dos dados analisados
        Book book1 = new Book(parts1[0], parts1[1], Integer.parseInt(parts1[2]));
        Book book2 = new Book(parts2[0], parts2[1], Integer.parseInt(parts2[2]));
        Book book3 = new Book(parts3[0], parts3[1], Integer.parseInt(parts3[2]));
        
        // TODO: Criar um ArrayList e adicionar todos os três livros
        ArrayList<Book> books = new ArrayList<>();
        books.add(book1);
        books.add(book2);
        books.add(book3);
        
        // TODO: Ordenar usando a ordenação natural (por ano) e imprimir cada livro
        Collections.sort(books);
        for (Book book : books) {
            System.out.println(book);
        }
        
        // TODO: Imprimir uma linha vazia
        System.out.println();
        
        // TODO: Ordenar por título usando TitleComparator e imprimir cada livro
        Collections.sort(books, new TitleComparator());
        for (Book book : books) {
            System.out.println(book);
        }
        
        // TODO: Imprimir uma linha vazia
        System.out.println();
        
        // TODO: Ordenar por autor usando AuthorComparator e imprimir cada livro
        Collections.sort(books, new AuthorComparator());
        for (Book book : books) {
            System.out.println(book);
        }
    }
}