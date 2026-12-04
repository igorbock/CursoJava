import java.util.Objects;

// TODO: Faça esta classe implementar Comparable<Book>
class Book implements Comparable<Book> {
    // TODO: Declare os campos privados: title (String), author (String), year (int)
    private String title;
    private String author;
    private int year;

    // TODO: Crie um construtor que inicialize todos os campos
    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    // TODO: Crie getters para todos os campos
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    // TODO: Implemente o método compareTo() para ordenação natural por ano (ascendente)
    @Override
    public int compareTo(Book other) {
        return Integer.compare(this.year, other.year);
    }

    // TODO: Sobrescreva toString() para retornar: [title] by [author] ([year])
    @Override
    public String toString() {
        return title + " by " + author + " (" + year + ")";
    }

    // TODO: Sobrescreva equals() - dois livros são iguais se tiverem o mesmo título E autor
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book book = (Book) obj;
        return Objects.equals(this.title, book.title) && Objects.equals(this.author, book.author);
    }

    // TODO: Sobrescreva hashCode() usando Objects.hash() com title e author
    @Override
    public int hashCode() {
        return Objects.hash(this.title, this.author);
    }
}