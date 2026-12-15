// GenericBox.java - A abordagem moderna com segurança de tipos usando genéricos

// TODO: Declare a classe com um parâmetro de tipo T
class GenericBox<T> {
    // TODO: Declare um campo privado 'content' do tipo T
    private T content;
    
    // TODO: Crie um construtor que aceite um valor do tipo T e o armazene
    public GenericBox(T content) {
        this.content = content;
    }
    
    // TODO: Crie um método getContent() que retorne o tipo T
    public T getContent() {
        return this.content;
    }
}
