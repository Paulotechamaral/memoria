import java.util.HashSet;
import java.util.Set;

public class Main{
    public static void main(String[] args) {
        
        Set<Pessoa> pessoas = new HashSet<>();
        
        pessoas.add(new Pessoa("Ana", 20));
        pessoas.add(new Pessoa("Paulo", 25));
        pessoas.add(new Pessoa("Carlos", 30));
        pessoas.add(new Pessoa("Manuel", 100));
        pessoas.add(new Pessoa("Ana", 20));//duplicado
        pessoas.add(new Pessoa("Paulo", 25));//duplicado
        pessoas.add(new Pessoa("Carlos", 30));//duplicado
        pessoas.add(new Pessoa("Manuel", 100));//duplicado


        System.out.println("Quantidade final de pessoas no cadastro: " + pessoas.size());

        System.out.println("Pessoas cadastradas: ");
        for (Pessoa p : pessoas){
            System.out.println("Nome: " + p.getNome() + ", Idade: " + p.getIdade());
        }

        System.out.println("Explicação!");
        System.out.println("O HashSet não permite elementos duplicados.\n" + "Quando tentamos adicionar pessoas com o mesmo nome e idade,\n" + "o Java usa os metodos hashCode e equals para verificar se\n" + "o objeto ja existe.");
    }
}
