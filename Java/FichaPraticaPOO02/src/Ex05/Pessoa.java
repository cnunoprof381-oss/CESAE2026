package Ex05;

public class Pessoa {
    String nome;
    int idade;
    String cidade;
    String email;
    String telemovel;

    public String getCidade() {
        return cidade;
    }

    public Pessoa(String nome, int idade, String cidade, String email, String telemovel) {
        this.nome = nome;
        this.idade = idade;
        this.cidade = cidade;
        this.email = email;
        this.telemovel = telemovel;
    }

    public void exibirDetalhes(){
        System.out.println("Nome: " + this.nome + " | " + " Idade: " + this.idade + " | " + " Cidade: " + this.cidade + " | " + " Email: " + this.email
                           + " | " + " Telemovel: " + this.telemovel);
    }

}
