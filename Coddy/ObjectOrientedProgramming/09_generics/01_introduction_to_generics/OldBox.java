// OldBox.java - A abordagem anterior aos genéricos usando Object

class OldBox {
    // TODO: Declare um campo privado 'content' do tipo Object
    private Object content;

    // TODO: Crie um construtor que aceite um Object e o armazene
    public OldBox(Object content) {
        this.content = content;
    }
    
    // TODO: Crie um método getContent() que retorne o Object
    public Object getContent() {
        return this.content;
    }
}
