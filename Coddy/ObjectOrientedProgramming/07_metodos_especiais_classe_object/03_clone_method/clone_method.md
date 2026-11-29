Vamos criar um sistema de gerenciamento de documentos que demonstra a clonagem de objetos. Você criará uma classe Document que pode ser clonada para criar cópias independentes, permitindo que os usuários dupliquem documentos enquanto mantêm o original intacto.

Você organizará seu código em dois arquivos:

Document.java: crie uma classe que represente um documento e ofereça suporte à clonagem. Um Document tem três campos privados: title (String), author (String) e version (int). Inclua um construtor para inicializar todos os campos e métodos getter para cada um deles. Adicione também um método setVersion(int version) para atualizar o número da versão.
Faça sua classe Document implementar a interface Cloneable e sobrescreva o método clone() para retornar um Document. Trate a CloneNotSupportedException dentro do método encapsulando-a em uma RuntimeException.

Sobrescreva toString() para retornar: Document[title=X, author=Y, version=Z], em que X, Y e Z são os valores reais dos campos.

Main.java: dê vida à sua classe Document criando um documento e clonando-o. Você receberá três entradas: um título (String), um autor (String) e um número de versão (int).
Crie um Document original com esses valores e, em seguida, clone-o para criar uma cópia. Depois da clonagem, modifique a versão da cópia incrementando-a em 1 usando setVersion(). Isso demonstra que o clone é realmente independente do original.

Imprima três linhas:

Original: seguido pelo toString() do documento original
Clone: seguido pelo toString() do documento clonado
Independent: seguido por true ou false, indicando se o original e o clone são objetos diferentes (use a comparação !=)
Você receberá três entradas: o título do documento (String), o nome do autor (String) e o número de versão (int).

Observe como, depois de modificar a versão do clone, o documento original permanece inalterado. Isso prova que clone() criou uma cópia realmente independente!