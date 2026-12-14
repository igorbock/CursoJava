// TODO: Crie uma classe non-sealed SMSNotification que estende Notification
// - Use a palavra-chave 'non-sealed' para permitir extensão futura
// - Adicione um campo privado 'phoneNumber' (String)
// - Adicione um construtor que recebe message e phoneNumber
//   (chame super(message) para inicializar o pai)
// - Implement deliver() to return: "Sending SMS to [phoneNumber]: [message]"

non-sealed class SMSNotification extends Notification {
    private String phoneNumber;

    public SMSNotification(String message, String phoneNumber) {
        super(message);
        this.phoneNumber = phoneNumber;
    }

    String deliver() { return "Sending SMS to " + this.phoneNumber + ": " + super.message; }
}