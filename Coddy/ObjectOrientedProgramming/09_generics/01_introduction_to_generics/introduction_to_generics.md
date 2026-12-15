Vamos criar um sistema simples de armazenamento que demonstra o poder dos genéricos ao comparar a maneira antiga (usando Object com conversão de tipo) com a nova (usando genéricos com segurança de tipos).

Você criará três arquivos para ver a diferença na prática:

OldBox.java: Crie uma classe que armazene valores da maneira usada antes dos genéricos. Sua OldBox deve ter um campo privado content do tipo Object. Inclua um construtor que aceite um Object e o armazene, e um método getContent() que retorne o Object. Essa abordagem funciona, mas exige conversão de tipo ao recuperar valores.
GenericBox.java: Agora, crie a versão moderna e segura quanto aos tipos, usando genéricos. Sua GenericBox deve usar um parâmetro de tipo T em sua declaração. Ela precisa de um campo privado content do tipo T, um construtor que aceite um valor T e um método getContent() que retorne o tipo T. Não é necessária conversão de tipo ao usar essa classe!
Main.java: Demonstre as duas abordagens lado a lado. Você receberá duas entradas: uma palavra (String) e um número (inteiro).
Primeiro, use a abordagem antiga: crie uma OldBox que armazene a palavra, depois recupere-a convertendo o tipo para String e imprima: OldBox (with cast): [value]

Em seguida, use a abordagem genérica: crie uma GenericBox<String> que armazene a mesma palavra, recupere-a sem converter o tipo e imprima: GenericBox (no cast): [value]

Depois, mostre os genéricos funcionando com números inteiros: crie uma GenericBox<Integer> que armazene o número, recupere-o e imprima: GenericBox Integer: [value]

Por fim, imprima uma linha em branco seguida de: Type safety: Generics catch errors at compile time!

Você receberá duas entradas, nesta ordem: uma palavra (String) e um número (inteiro como String, que você analisará).

Observe a principal diferença: com OldBox, você precisa converter o tipo usando (String) box.getContent() e torcer para que o tipo esteja correto. Com GenericBox, o compilador conhece o tipo e não é necessária nenhuma conversão. Esse é o principal benefício dos genéricos: segurança de tipos sem o incômodo das conversões!