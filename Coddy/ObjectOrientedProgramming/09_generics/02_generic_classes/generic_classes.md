Vamos criar um sistema de registro de presentes que demonstra o poder das classes genéricas. Você criará um sistema de armazenamento flexível que pode conter qualquer tipo de item de presente, além de um registro que associa nomes de presentes aos seus detalhes usando vários parâmetros de tipo.

Você organizará seu código em três arquivos:

GiftBox.java: crie uma classe genérica que possa envolver qualquer tipo de presente. Sua GiftBox<T> deve ter um campo privado item do tipo T e um campo privado wrapped (booleano) que começa como false. Inclua um construtor que aceite o item, um método getItem() que retorne o item, um método wrap() que defina wrapped como true e um método isWrapped() que retorne o status de wrapped. Adicione um método getStatus() que retorne [item] (wrapped) ou [item] (unwrapped), dependendo do estado de wrapped.
Registry.java: crie uma classe genérica com dois parâmetros de tipo que associe um destinatário ao seu presente. Sua Registry<K, V> deve ter campos privados recipient do tipo K e gift do tipo V. Inclua um construtor que aceite ambos os valores, métodos getter getRecipient() e getGift(), e um método getEntry() que retorne: [recipient] -> [gift]
Main.java: dê vida ao seu registro de presentes! Você receberá três entradas: o nome do destinatário (String), a descrição do presente (String) e o valor do presente (inteiro que representa dólares).
Primeiro, crie uma GiftBox<String> contendo a descrição do presente. Envolva-a usando o método wrap() e, em seguida, imprima seu status.

Depois, crie uma GiftBox<Integer> contendo o valor do presente (representando o valor de um cartão-presente). Não envolva esta: imprima seu status para mostrar que ela está desembrulhada.

Por fim, crie uma Registry<String, String> associando o nome do destinatário à descrição do presente e imprima a entrada do registro.

Você receberá três entradas, nesta ordem: nome do destinatário, descrição do presente e valor do presente (como um inteiro).

Observe como a mesma classe GiftBox funciona perfeitamente tanto com os tipos String quanto com Integer: essa é a beleza dos genéricos! E a classe Registry demonstra como vários parâmetros de tipo permitem criar associações flexíveis entre quaisquer dois tipos.