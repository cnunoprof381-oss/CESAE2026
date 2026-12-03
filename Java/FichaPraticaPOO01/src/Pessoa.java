public class Pessoa {
    private String nome;
    private int idade;
    private int alturaCM;

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setAlturaCM(int alturaCM) {
        this.alturaCM = alturaCM;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public int getAlturaCM() {
        return alturaCM;
    }
    public Pessoa(String nome, int idade, int alturaCM){
        this.nome = nome;
        this.idade = idade;
        this.alturaCM = alturaCM;
    }
}
