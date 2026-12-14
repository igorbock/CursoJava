import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Leia as quatro entradas
        String message = scanner.nextLine();
        String email = scanner.nextLine();
        String phoneNumber = scanner.nextLine();
        String deviceId = scanner.nextLine();
        
        // TODO: Crie um de cada tipo de notificação usando a mesma mensagem
        // - EmailNotification com message e email
        // - SMSNotification com message e phoneNumber
        // - PushNotification com message e deviceId
        EmailNotification emailNot = new EmailNotification(message, email);
        SMSNotification sms = new SMSNotification(message, phoneNumber);
        PushNotification push = new PushNotification(message, deviceId);
        
        // TODO: Armazene todas as três notificações em um array Notification[]
        // Isso demonstra polimorfismo com sealed classes
        Notification[] arr = new Notification[] {emailNot, sms, push};
        
        // TODO: Itere pelo array e imprima o resultado de deliver()
        // para cada notificação
        for (Notification item : arr) {
            System.out.println(item.deliver());
        }
        
    }
}
