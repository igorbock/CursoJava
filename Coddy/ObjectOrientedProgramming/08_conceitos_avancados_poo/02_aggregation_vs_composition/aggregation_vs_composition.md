Vamos criar um sistema de cursos universitários que demonstra agregação e composição. Você verá como um Course possui seus objetos Lecture (composição), enquanto apenas referencia objetos Professor que existem independentemente (agregação).

Você organizará seu código em quatro arquivos:

Professor.java: Crie uma classe que represente um professor que pode existir independentemente de qualquer curso. Um Professor tem dois campos privados: name (String) e department (String). Inclua um construtor para inicializar ambos os campos e métodos getter para cada um. Sobrescreva toString() para retornar: Prof. [name] ([department])
Lecture.java: Crie uma classe que represente uma aula que só faz sentido dentro de um curso. Uma Lecture tem dois campos privados: topic (String) e durationMinutes (int). Inclua um construtor e getters. Sobrescreva toString() para retornar: Lecture: [topic] ([durationMinutes] min)
Course.java: É aqui que você demonstrará as duas relações! Um Course tem três campos privados: title (String), professor (Professor - agregação) e lectures (um array de objetos Lecture - composição).
O construtor recebe o título do curso, um objeto Professor (passado de fora - agregação) e o número de aulas. Dentro do construtor, crie o array de Lecture e preencha-o com novos objetos Lecture. Para cada aula no índice i, crie-a com o tópico "Topic " + (i + 1) e a duração de 45 minutos. Essa criação interna demonstra a composição.

Adicione um método getInfo() que retorne uma String com várias linhas:

Course: [title]
Instructor: [professor.toString()]
Lectures: [number of lectures]
Adicione também um método listLectures() que retorne uma String com o toString() de cada aula em sua própria linha.

Main.java: Junte tudo! Você receberá quatro entradas: nome do professor (String), departamento do professor (String), título do curso (String) e número de aulas (int).
Primeiro, crie um Professor com o nome e o departamento fornecidos. Esse professor existe independentemente. Em seguida, crie um Course, passando o título, o professor (agregação) e a quantidade de aulas (o curso criará suas próprias aulas internamente - composição).

Imprima o resultado de getInfo(), depois imprima uma linha vazia e, em seguida, imprima o resultado de listLectures().

Você receberá quatro entradas nesta ordem: nome do professor, departamento, título do curso e número de aulas.

Observe a principal diferença: o Professor é criado fora do Course e passado para ele (agregação: o professor poderia dar aulas em outros cursos ou existir sem este curso). As Lectures são criadas dentro do construtor do Course (composição). Elas pertencem exclusivamente a este curso e não existiriam sem ele.