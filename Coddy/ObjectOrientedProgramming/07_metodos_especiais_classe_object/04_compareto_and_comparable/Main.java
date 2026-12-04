import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Leia três linhas de dados de filmes
        String line1 = scanner.nextLine();
        String line2 = scanner.nextLine();
        String line3 = scanner.nextLine();
        
        // Crie um ArrayList para armazenar objetos Movie
        ArrayList<Movie> movies = new ArrayList<>();
        
        // Analise cada linha (formato: title,director,rating)
        String[] parts1 = line1.split(",");
        String[] parts2 = line2.split(",");
        String[] parts3 = line3.split(",");
        
        // Crie objetos Movie e adicione-os à lista
        movies.add(new Movie(parts1[0], parts1[1], Double.parseDouble(parts1[2])));
        movies.add(new Movie(parts2[0], parts2[1], Double.parseDouble(parts2[2])));
        movies.add(new Movie(parts3[0], parts3[1], Double.parseDouble(parts3[2])));
        
        // Ordene a lista usando Collections.sort()
        Collections.sort(movies);
        
        // Imprima cada filme (um por linha)
        for (Movie movie : movies) {
            System.out.println(movie);
        }
    }
}
