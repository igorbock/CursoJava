Vamos criar um sistema de ordenação de funcionários que demonstra o poder da interface Comparator. Você criará vários comparadores para ordenar funcionários de diferentes maneiras, por salário e por nome, sem modificar a própria classe Employee.

Você organizará seu código em quatro arquivos:

Employee.java: Crie uma classe que represente um funcionário com três campos privados: name (String), department (String) e salary (double). Inclua um construtor para inicializar todos os campos e métodos getter para cada um deles. Sobrescreva toString() para retornar: [name] ([department]) - $[salary]
SalaryComparator.java: Crie um comparador que ordene os funcionários por salário em ordem decrescente (os mais bem pagos primeiro). Implemente a interface Comparator<Employee> e seu método compare(). Use Double.compare() para comparar valores de salário com segurança.
NameComparator.java: Crie outro comparador que ordene os funcionários alfabeticamente por nome em ordem crescente (de A a Z). Implemente Comparator<Employee> e use o método compareTo() de String para a comparação.
Main.java: Reúna tudo criando uma lista de funcionários e ordenando-a usando seus comparadores. Você receberá os dados de três funcionários, cada um em uma linha separada, no formato: name,department,salary
Crie um ArrayList de funcionários e, em seguida, demonstre as duas abordagens de ordenação:

Primeiro, ordene por salário usando seu SalaryComparator e imprima cada funcionário
Imprima uma linha vazia
Depois, ordene por nome usando seu NameComparator e imprima cada funcionário
Você receberá três linhas de entrada, cada uma contendo os dados de um funcionário no formato: name,department,salary

Por exemplo, uma linha de entrada poderia ser: Alice,Engineering,75000.0

Lembre-se de importar java.util.Comparator nos arquivos dos comparadores e java.util.ArrayList, java.util.Collections e java.util.Scanner no seu arquivo Main. Observe como os comparadores permitem definir várias estratégias de ordenação externamente: a classe Employee não precisa saber nada sobre como pode ser ordenada!