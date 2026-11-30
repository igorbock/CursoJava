import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Ler entradas
        String title = scanner.nextLine();
        String author = scanner.nextLine();
        int version = scanner.nextInt();
        
        // TODO: Crie um Document original com os valores de entrada
        Document document = new Document(title, author, version);

        // TODO: Clone o documento original para criar uma cópia
        Document clone = document.clone();
        
        // TODO: Modifique a version do clone incrementando-a em 1
        clone.setVersion(version + 1);
        
        // TODO: Imprima "Original: " seguido do documento original
        System.out.println("Original: " + document.toString());
        
        // TODO: Imprima "Clone: " seguido do documento clonado
        System.out.println("Clone: " + clone.toString());
        
        // TODO: Imprima "Independent: " seguido de true/false (verifique se original != clone)
        System.out.println("Independent: " + !document.equals(clone));
        
    }
}