Vamos criar um sistema de notificações que demonstra classes seladas restringindo quais tipos de notificações podem existir na sua aplicação. Você criará uma hierarquia na qual somente tipos específicos de notificações são permitidos, e cada tipo tratará a entrega de uma maneira diferente.

Você organizará seu código em quatro arquivos:

Notification.java: Crie uma classe abstrata selada que sirva como base para todas as notificações. Ela deve permitir exatamente três subclasses: EmailNotification, SMSNotification e PushNotification. Sua classe selada precisa de um campo protegido message (String), um construtor para inicializá-lo, um getter para a mensagem e um método abstrato deliver() que retorne uma String descrevendo como a notificação é enviada.
EmailNotification.java: Crie uma classe final que estenda Notification. Uma EmailNotification tem um campo privado adicional recipient (String) para o endereço de e-mail. Seu construtor deve receber tanto a mensagem quanto o destinatário, chamando o construtor da classe pai com super(). O método deliver() deve retornar: Sending email to [recipient]: [message]
SMSNotification.java: Crie uma classe non-sealed que estenda Notification. Isso permite que outras classes a estendam, se necessário, no futuro. Uma SMSNotification tem um campo privado adicional phoneNumber (String). Seu construtor recebe a mensagem e o número de telefone. O método deliver() deve retornar: Sending SMS to [phoneNumber]: [message]
PushNotification.java: Crie uma classe final que estenda Notification. Uma PushNotification tem um campo privado adicional deviceId (String). Seu construtor recebe a mensagem e o ID do dispositivo. O método deliver() deve retornar: Sending push to device [deviceId]: [message]
Main.java: Reúna seu sistema de notificações! Você receberá quatro entradas: uma mensagem (String), um endereço de e-mail (String), um número de telefone (String) e um ID de dispositivo (String).
Crie uma notificação de cada tipo usando a mesma mensagem, mas suas respectivas informações de contato. Armazene as três em um array do tipo Notification[] para demonstrar o polimorfismo com classes seladas. Em seguida, percorra o array e imprima o resultado da chamada de deliver() em cada notificação.

Você receberá quatro entradas, nesta ordem: mensagem, endereço de e-mail, número de telefone e ID de dispositivo.

Observe como a classe selada restringe a hierarquia: somente as três classes permitidas podem estender Notification. Cada subclasse deve se declarar como final, sealed ou non-sealed. Isso oferece controle completo sobre sua hierarquia de tipos, enquanto ainda permite o polimorfismo!


