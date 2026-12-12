Vamos criar um sistema de reserva de ingressos de cinema que demonstra a elegância dos records do Java. Você verá como os records eliminam código boilerplate, permitindo ainda adicionar métodos personalizados e validação.

Você organizará seu código em três arquivos:

Movie.java: Crie um record que represente um filme com três componentes: title (String), genre (String) e durationMinutes (int). Adicione um método personalizado chamado getFormattedDuration() que retorne a duração em um formato amigável: [hours]h [minutes]m (por exemplo, 142 minutos se tornam 2h 22m). Use divisão inteira e módulo para calcular as horas e os minutos restantes.
Ticket.java: Crie um record que represente um ingresso de cinema com três componentes: movie (Movie), seatNumber (String) e price (double). Adicione um construtor compacto que valide o preço; se o preço for menor ou igual a zero, lance uma IllegalArgumentException com a mensagem Price must be positive. Adicione também um método personalizado chamado printTicket() que retorne uma string multilinha:
========== TICKET ==========
Movie: [movie title]
Genre: [movie genre]
Duration: [formatted duration from movie]
Seat: [seatNumber]
Price: $[price]
============================
Main.java: Reúna seu sistema de reservas! Você receberá cinco entradas: título do filme (String), gênero (String), duração em minutos (int), número do assento (String) e preço do ingresso (double).
Crie um record Movie com as três primeiras entradas e, em seguida, crie um record Ticket com o filme, o número do assento e o preço. Imprima o resultado da chamada de printTicket() no seu ingresso.

Você receberá cinco entradas na seguinte ordem: título do filme, gênero, duração (minutos), número do assento e preço.

Observe como os records são mais limpos em comparação com as classes tradicionais: não é necessário escrever construtores, getters, toString(), equals() ou hashCode(). O construtor compacto permite adicionar validação sem repetir atribuições de campos, e você ainda pode adicionar métodos personalizados quando necessário!