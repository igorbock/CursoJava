// TODO: Faça esta classe implementar a interface Cloneable
class Document implements Cloneable {
    // TODO: Declare os campos privados: title (String), author (String), version (int)
    private String title;
    private String author;
    private int version;

    // TODO: Crie um construtor que inicialize todos os três campos
    public Document(String title, String author, int version) {
        this.title = title;
        this.author = author;
        this.version = version;
    }
    
    // TODO: Crie métodos getter para title, author e version
    public String getTitle() {
        return this.title;
    }
    public String getAuthor() {
        return this.author;
    }
    public int getVersion() {
        return this.version;
    }
    
    // TODO: Crie o método setVersion(int version) para atualizar a version
    public void setVersion(int version) {
        this.version = version;
    }
    
    // TODO: Sobrescreva o método clone()
    // - O tipo de retorno deve ser Document
    // - Chame super.clone() e faça o cast para Document
    // - Trate CloneNotSupportedException encapsulando-a em RuntimeException
    @Override
    public Document clone() {
        try {
            return (Document) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    } 
    
    // TODO: Sobrescreva toString() para retornar:
    // Document[title=X, author=Y, version=Z]
    @Override
    public String toString() {
        return "Document[title=" + this.title + ", author=" + this.author + ", version=" + this.version + "]";
    }
}