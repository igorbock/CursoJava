// Classe genérica que pode embrulhar qualquer tipo de presente
class GiftBox<T> {
    // TODO: Declare o campo privado 'item' do tipo T
    // TODO: Declare o campo privado 'wrapped' (boolean) inicializado como false
    private T item;
    private boolean wrapped = false;
    
    // TODO: Crie o construtor que aceita o item
    public GiftBox(T item) {
        this.item = item;
    }
    
    // TODO: Implemente o método getItem() que retorna o item
    public T getItem() {
        return this.item;
    }
    
    // TODO: Implemente o método wrap() que define wrapped como true
    public void wrap() {
        this.wrapped = true;
    }
    
    // TODO: Implemente o método isWrapped() que retorna o status de wrapped
    public boolean isWrapped() {
        return this.wrapped;
    }
    
    // TODO: Implemente o método getStatus() que retorna:
    // "[item] (wrapped)" ou "[item] (unwrapped)" dependendo do estado de wrapped
    public String getStatus() {
        if (this.wrapped) {
            return this.item + " (wrapped)";
        } else {
            return this.item + " (unwrapped)";
        }
    }
}
