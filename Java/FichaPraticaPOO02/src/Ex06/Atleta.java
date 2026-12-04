package Ex06;

public class Atleta {
    private String nome;
    private String modalidade;
    private int altura;
    private double peso;

    private String paisOrigem;
    private int ranking;

    public Atleta(String nome, String modalidade, int altura, double peso, String paisOrigem, int ranking){

        this.nome = nome;
        this.modalidade = modalidade;
        this.altura = altura;
        this.peso = peso;
        this.paisOrigem = paisOrigem;
        this.ranking = ranking;

    }

    public void exibirDetalhes(){
        System.out.println("Atleta{" +
                "nome='" + nome + '\'' +
                ", modalidade='" + modalidade + '\'' +
                ", altura=" + altura +
                ", peso=" + peso +
                ", paisOrigem='" + paisOrigem + '\'' +
                ", ranking=" + ranking +
                '}');
    }
}
