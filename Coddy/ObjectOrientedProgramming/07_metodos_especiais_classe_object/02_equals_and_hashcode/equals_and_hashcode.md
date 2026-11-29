Ao comparar objetos em Java, o operador == verifica se duas referências apontam para o mesmo local de memória. Para comparar o conteúdo real dos objetos, você precisa sobrescrever o método equals().

public class Person {
    private String name;
    private int age;
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Person person = (Person) obj;
        return age == person.age && name.equals(person.name);
    }
}
O método equals() segue um padrão comum: primeiro, verifique se é o mesmo objeto; depois, confira o tipo; e, por fim, compare os campos relevantes.

Sempre que você sobrescrever equals(), também deverá sobrescrever hashCode(). Esse é um contrato em Java: objetos iguais devem ter o mesmo código hash. Coleções baseadas em hash, como HashMap e HashSet, dependem dessa regra para funcionar corretamente.

@Override
public int hashCode() {
    return Objects.hash(name, age);
}
O método utilitário Objects.hash() gera um código hash a partir dos mesmos campos usados em equals(). Se dois objetos Person tiverem o mesmo nome e a mesma idade, serão considerados iguais e produzirão códigos hash idênticos, garantindo um comportamento consistente em coleções.