class Movie implements Comparable<Movie> {
    // Campos privados
    private String title;
    private String director;
    private double rating;
    
    // Construtor que inicializa todos os campos
    public Movie(String title, String director, double rating) {
        this.title = title;
        this.director = director;
        this.rating = rating;
    }
    
    // Métodos getter
    public String getTitle() {
        return title;
    }
    
    public String getDirector() {
        return director;
    }
    
    public double getRating() {
        return rating;
    }
    
    // Sobrescreva o método compareTo()
    // Os filmes devem ser ordenados pela avaliação em ordem DECRESCENTE (maior primeiro)
    @Override
    public int compareTo(Movie other) {
        return Double.compare(other.rating, this.rating);
    }
    
    // Sobrescreva o método toString()
    // Formato: [title] por [director] - Avaliação: [rating]
    @Override
    public String toString() {
        return title + " by " + director + " - Rating: " + rating;
    }
}
