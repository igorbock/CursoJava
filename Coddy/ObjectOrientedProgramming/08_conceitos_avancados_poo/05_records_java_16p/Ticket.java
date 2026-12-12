// TODO: Crie um record chamado Ticket com três componentes:
// - movie (Movie)
// - seatNumber (String)
// - price (double)

// TODO: Adicione um construtor compacto que valida o preço
// Se price <= 0, lance IllegalArgumentException com a mensagem "Price must be positive"

// TODO: Adicione um método personalizado printTicket() que retorna uma string de múltiplas linhas:
// ========== TICKET ==========
// Movie: [título do filme]
// Genre: [gênero do filme]
// Duration: [duração formatada do movie]
// Seat: [seatNumber]
// Preço: $[price]
// ============================

record Ticket(Movie movie, String seatNumber, double price) {
    
    // TODO: Adicione um construtor compacto com validação de preço
    public Ticket {
        if (price <= 0) throw new IllegalArgumentException("Price must be positive");
    }
    
    // TODO: Implemente o método printTicket()
    public String printTicket() {
        return "========== TICKET ==========\n"
                + "Movie: " + movie.title() + "\n"
                + "Genre: " + movie.genre() + "\n"
                + "Duration: " + movie.getFormattedDuration() + "\n"
                + "Seat: " + seatNumber + "\n"
                + "Preço: $" + price + "\n"
                + "============================";
    }
}
