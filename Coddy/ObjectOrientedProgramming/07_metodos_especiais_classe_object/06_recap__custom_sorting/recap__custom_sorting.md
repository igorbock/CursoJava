Vamos criar um gerenciador de coleção de livros que reúne tudo o que você aprendeu sobre métodos especiais e ordenação. Você criará uma classe Book com implementações adequadas de toString(), equals(), hashCode() e ordenação natural via Comparable, além de comparadores externos para opções flexíveis de ordenação.

Você organizará seu código em quatro arquivos:

Book.java: crie uma classe que represente um livro com três campos privados: title (String), author (String) e year (int). Inclua um construtor e getters para todos os campos.
Sua classe Book deve implementar Comparable<Book>, com ordenação natural por year em ordem crescente (do mais antigo para o mais recente).

Sobrescreva toString() para retornar: [title] by [author] ([year])

Sobrescreva equals() para que dois livros sejam iguais quando tiverem o mesmo title E o mesmo author. Sobrescreva hashCode() usando Objects.hash() com os mesmos campos.

TitleComparator.java: crie um comparador que ordene os livros alfabeticamente por título em ordem crescente (de A a Z).
AuthorComparator.java: crie um comparador que ordene os livros alfabeticamente por autor em ordem crescente (de A a Z).
Main.java: reúna tudo! Você receberá os dados de três livros, cada um em uma linha separada, no formato: title,author,year
Crie um ArrayList de livros e demonstre as três abordagens de ordenação:

Ordene usando a ordenação natural (por ano) e imprima cada livro
Imprima uma linha vazia
Ordene por título usando TitleComparator e imprima cada livro
Imprima uma linha vazia
Ordene por autor usando AuthorComparator e imprima cada livro
Você receberá três linhas de entrada, cada uma contendo os dados de um livro no formato: title,author,year

Por exemplo: 1984,George Orwell,1949

Lembre-se de importar java.util.Objects em Book.java, java.util.Comparator nos arquivos dos comparadores e java.util.ArrayList, java.util.Collections e java.util.Scanner em Main.java.