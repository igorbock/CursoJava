import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Ler entradas
        String recipientName = scanner.nextLine();
        String giftDescription = scanner.nextLine();
        int giftValue = scanner.nextInt();
        
        // TODO: Criar um GiftBox<String> contendo a descrição do presente
        // TODO: Embrulhá-lo usando o método wrap()
        // TODO: Imprimir seu status usando getStatus()
        GiftBox<String> giftBox = new GiftBox<String>(giftDescription);
        giftBox.wrap();
        System.out.println(giftBox.getStatus());
        
        // TODO: Criar um GiftBox<Integer> contendo o valor do presente
        // TODO: Não embrulhe este - imprima seu status (deve mostrar desembrulhado)
        GiftBox<Integer> giftInteger = new GiftBox<Integer>(giftValue);
        System.out.println(giftInteger.getStatus());
        
        // TODO: Criar um Registry<String, String> pareando o destinatário com a descrição do presente
        // TODO: Imprimir a entrada do registro usando getEntry()
        Registry<String, String> registry = new Registry<String, String>(recipientName, giftDescription);
        System.out.println(registry.getEntry());
    }
}
