class ShoppingCart {
    // TODO: Adicione um campo privado para customerName
    private String customerName;

    // TODO: Crie um construtor que receba customerName
    public ShoppingCart(String customerName) {
        this.customerName = customerName;
    }

    // TODO: Crie uma classe interna aninhada Item com:
    //       - campos privados: name (String), price (double)
    //       - construtor para inicializar ambos os campos
    //       - método getDetails() que retorna: "[name]: $[price]"
    class Item {
        private String name;
        private double price;

        public Item(String name, double price) {
            this.name = name;
            this.price = price;
        }

        public String getDetails() {
            return name + ": $" + price;
        }
    }   
    
    // TODO: Crie o método checkout que receba um Item e um percentual de desconto (double)
    //       Dentro de checkout():
    //       1. Crie uma classe interna local DiscountCalculator com o método:
    //          applyDiscount(double originalPrice) - retorna o preço após o desconto
    //       2. Use DiscountCalculator para calcular o preço final
    //       3. Crie uma classe interna anônima que implemente Formatter
    //          para formatar e retornar a string do recibo:
    //          --- Receipt ---
    //          Cliente: [customerName]
    //          Item: [detalhes do item]
    //          Desconto: [discount]%
    //          Final Price: $[preço calculado]
    public void Checkout(Item item, double discount) {
        // Classe interna local para calcular o desconto
        class DiscountCalculator {
            public double applyDiscount(double originalPrice) {
                return originalPrice * (1 - discount / 100);
            }
        }

        DiscountCalculator calculator = new DiscountCalculator();
        double finalPrice = calculator.applyDiscount(item.price);

        // Classe interna anônima para formatar o recibo
        Formatter receiptFormatter = new Formatter() {
            @Override
            public String format() {
                return "--- Receipt ---\n" +
                       "Customer: " + customerName + "\n" +
                       "Item: " + item.getDetails() + "\n" +
                       "Discount: " + discount + "%\n" +
                       "Final Price: $" + finalPrice;
            }
        };

        // Imprime o recibo formatado
        System.out.println(receiptFormatter.format());
    }
}
