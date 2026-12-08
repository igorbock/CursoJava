Vamos criar um sistema de carrinho de compras que demonstra os três tipos de classes internas. Você vai criar um ShoppingCart que usa uma classe interna aninhada para representar itens, uma classe interna local para calcular descontos e uma classe interna anônima para formatar o recibo final.

Você vai organizar seu código em três arquivos:

ShoppingCart.java: Crie a classe externa que gerencia a experiência de compra. Seu ShoppingCart deve ter um campo privado customerName (String).
Dentro de ShoppingCart, defina uma classe interna aninhada chamada Item com dois campos privados: name (String) e price (double). Crie um construtor para Item que inicialize os dois campos e um método getDetails() que retorne: [name]: $[price]

Seu ShoppingCart precisa de um construtor que receba o nome do cliente e de um método chamado checkout() que aceite um Item e uma porcentagem de desconto (double). Dentro de checkout():

Crie uma classe interna local chamada DiscountCalculator com um método applyDiscount(double originalPrice) que retorne o preço após a aplicação da porcentagem de desconto, calculado como originalPrice - (originalPrice * discount / 100).
Use a classe local para calcular o preço final.
Crie uma classe interna anônima que implemente a interface Formatter (que você vai definir) para formatar o recibo. A classe anônima deve sobrescrever um método format() que retorne uma string de recibo com várias linhas.
O método checkout() deve retornar a string do recibo formatado neste formato exato:

--- Receipt ---
Customer: [customerName]
Item: [item details from getDetails()]
Discount: [discount]%
Final Price: $[calculated price]
Formatter.java: Defina uma interface simples com um único método: String format(). Essa interface será implementada pela sua classe interna anônima dentro do método checkout.
Main.java: Dê vida ao seu carrinho de compras! Você receberá três entradas: nome do cliente (String), nome do item (String) e preço do item (double). A porcentagem de desconto é fixa em 10.0.
Crie um ShoppingCart com o nome do cliente. Em seguida, crie um Item usando a sintaxe de referência à classe externa: cart.new Item(name, price). Chame checkout() com o item e o desconto e imprima o recibo retornado.

Você receberá três entradas nesta ordem: nome do cliente, nome do item e preço do item.

Por exemplo, se as entradas forem Alice, Laptop e 1000.0, o preço final após um desconto de 10% será 900.0.

Observe como cada tipo de classe interna tem uma finalidade diferente: a classe aninhada agrupa dados relacionados à classe externa, a classe local encapsula a lógica necessária apenas dentro de um método, e a classe anônima oferece uma implementação rápida e pontual de uma interface!