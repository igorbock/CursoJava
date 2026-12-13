import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Ler as entradas
        String customerName = scanner.nextLine();
        String sizeName = scanner.nextLine();
        
        // Converter sizeName para o enum CoffeeSize usando valueOf()
        CoffeeSize size = CoffeeSize.valueOf(sizeName);
        
        // Criar um Order com o nome do cliente e o tamanho
        Order order = new Order(customerName, size);
        
        // Imprimir o recibo
        System.out.println(order.getReceipt());
        
        // Imprimir uma linha vazia
        System.out.println();
        
        // Exibir o menu completo iterando por todos os valores de CoffeeSize
        for (CoffeeSize coffeeSize : CoffeeSize.values()) {
            System.out.println(coffeeSize.getDescription());
        }
        
    }
}
