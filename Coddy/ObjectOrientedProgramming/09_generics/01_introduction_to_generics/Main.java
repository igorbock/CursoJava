import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String word = scanner.nextLine();
        int number = Integer.parseInt(scanner.nextLine());
        
        // TODO: Crie uma OldBox que armazene a palavra
        // Recupere com conversão para String e imprima: "OldBox (with cast): [value]"
        OldBox old = new OldBox(word);
        String message = (String) old.getContent();
        System.out.println("OldBox (with cast): " + message);
        
        // TODO: Crie uma GenericBox<String> que armazene a palavra
        // Recupere sem conversão e imprima: "GenericBox (no cast): [value]"
        GenericBox<String> generic = new GenericBox<String>(word);
        System.out.println("GenericBox (no cast): " + generic.getContent());

        
        // TODO: Crie uma GenericBox<Integer> que armazene o número
        // Recupere e imprima: "GenericBox Integer: [value]"
        GenericBox<Integer> genericInt = new GenericBox<Integer>(number);
        System.out.println("GenericBox Integer: " + genericInt.getContent());
        
        // TODO: Imprima uma linha em branco e depois imprima:
        // "Type safety: Generics catch errors at compile time!"
        System.out.println();
        System.out.println("Type safety: Generics catch errors at compile time!");
    }
}
