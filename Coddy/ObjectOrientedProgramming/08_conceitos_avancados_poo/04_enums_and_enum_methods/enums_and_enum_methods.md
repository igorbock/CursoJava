Vamos criar um sistema de pedidos de uma cafeteria que demonstra o poder de enums com campos, construtores e métodos. Você criará um enum CoffeeSize que armazena informações de preços e um sistema para processar pedidos de clientes.

Você organizará seu código em três arquivos:

CoffeeSize.java: Crie um enum que represente os tamanhos de café com seus respectivos preços. Seu enum deve ter três constantes: SMALL, MEDIUM e LARGE, com preços de 2.50, 3.50 e 4.50, respectivamente.
Cada tamanho precisa de um campo privado price (double), um construtor para defini-lo e um método getPrice() para obtê-lo. Adicione também um método getDescription() que retorne uma string no formato: [size name] - $[price] (por exemplo: SMALL - $2.5)

Order.java: Crie uma classe que represente um pedido de café. Um Order tem dois campos privados: customerName (String) e size (CoffeeSize). Inclua um construtor para inicializar ambos os campos e métodos getter para cada um.
Adicione um método getReceipt() que retorne uma string com várias linhas:

Order for: [customerName]
Size: [size description from getDescription()]
Total: $[price from the size]
Main.java: Dê vida à sua cafeteria! Você receberá duas entradas: um nome de cliente (String) e um nome de tamanho (String como "SMALL", "MEDIUM" ou "LARGE").
Primeiro, use CoffeeSize.valueOf() para converter a string do tamanho na constante de enum correspondente. Crie um Order com o nome do cliente e o tamanho e, em seguida, imprima o recibo.

Depois de imprimir o recibo, imprima uma linha vazia e, então, exiba o menu completo iterando por todos os valores de CoffeeSize usando o método values(). Para cada tamanho, imprima sua descrição em uma linha separada.

Você receberá duas entradas na ordem: nome do cliente e nome do tamanho (um entre "SMALL", "MEDIUM" ou "LARGE").

Observe como o enum encapsula tanto a identidade do tamanho quanto seu preço associado, de forma muito mais organizada do que usar constantes separadas ou números mágicos em todo o código!