// Classe genérica com dois parâmetros de tipo que associa um destinatário ao seu presente
class Registry<K, V> {
    // TODO: Declare o campo privado 'recipient' do tipo K
    // TODO: Declare o campo privado 'gift' do tipo V
    private K recipient;
    private V gift;
    
    // TODO: Crie o construtor que aceita ambos os valores
    public Registry(K recipient, V gift) {
        this.recipient = recipient;
        this.gift = gift;
    }
    
    // TODO: Implemente o método getRecipient()
    public K getRecipient() {
        return this.recipient;
    }
    
    // TODO: Implemente o método getGift()
    public V getGift() {
        return this.gift;
    }
    
    // TODO: Implemente o método getEntry() que retorna:
    // "[recipient] -> [gift]"
    public String getEntry() {
        return this.recipient + " -> " + this.gift;
    }
}
