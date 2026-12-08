import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Leia as entradas
        String customerName = scanner.nextLine();
        String itemName = scanner.nextLine();
        double itemPrice = scanner.nextDouble();
        
        double discount = 10.0;
        
        // TODO: Crie um ShoppingCart com o nome do cliente
        ShoppingCart cart = new ShoppingCart(customerName);
        
        // TODO: Crie um Item usando: cart.new Item(itemName, itemPrice)
        ShoppingCart.Item item = cart.new Item(itemName, itemPrice);
        
        // TODO: Chame checkout() com o item e o desconto e, em seguida, imprima o resultado
        cart.Checkout(item, discount);
        
    }
}
