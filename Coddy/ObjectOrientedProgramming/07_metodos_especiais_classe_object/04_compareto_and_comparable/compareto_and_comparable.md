Vamos criar um sistema de classificação de filmes que usa a interface Comparable para ordenar filmes pelas notas. Você vai criar uma classe Movie que sabe como se comparar com outros filmes, permitindo a ordenação automática da maior para a menor nota.

Você vai organizar seu código em dois arquivos:

Movie.java: Crie uma classe que represente um filme que possa ser comparado com outros filmes. Um Movie tem três campos privados: title (String), director (String) e rating (double, de 0.0 a 10.0). Inclua um construtor para inicializar todos os campos e métodos getter para cada um.
Faça sua classe Movie implementar Comparable<Movie> e sobrescreva o método compareTo(). Os filmes devem ser ordenados pela nota em ordem decrescente (do maior para o menor). Ao comparar doubles, use Double.compare() para uma comparação segura: lembre-se de inverter a ordem na classificação decrescente!

Sobrescreva toString() para retornar: [title] by [director] - Rating: [rating]

Main.java: Dê vida à sua classe Movie criando uma lista de filmes e ordenando-os. Você receberá dados de entrada para três filmes, cada um em uma linha separada, no formato: title,director,rating
Analise cada linha para criar objetos Movie, adicione-os a um ArrayList e, em seguida, use Collections.sort() para ordenar a lista. Graças à sua implementação de Comparable, os filmes serão ordenados automaticamente pela nota!

Após a ordenação, imprima cada filme em sua própria linha usando o formato de toString(). O filme com a maior nota deve aparecer primeiro.

Você receberá três linhas de entrada, cada uma contendo dados de um filme no formato: title,director,rating

Por exemplo, uma linha de entrada poderia ser assim: Inception,Christopher Nolan,8.8

Lembre-se de importar java.util.ArrayList, java.util.Collections e java.util.Scanner no seu arquivo Main. Perceba como implementar Comparable permite ordenar seus objetos personalizados com uma única chamada de método: não é necessário nenhum comparador adicional!


