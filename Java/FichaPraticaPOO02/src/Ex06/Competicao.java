package Ex06;

public class Competicao {
    private String nome;
    private String pais;

    private Atleta[] listaDeAtletas;

    public Competicao(String nome, String pais, int num) {
        this.nome = nome;
        this.pais = pais;
        this.listaDeAtletas = new Atleta[num];
    }

    public void inscreverAtleta(Atleta atleta){
        for(int i = 0; i < this.listaDeAtletas.length; i++){
            if(this.listaDeAtletas[i] == null){
                this.listaDeAtletas[i] = atleta;
                return;
            }
        }
    }

    public void listarAtletas(){
        for(int i = 0; i < this.listaDeAtletas.length && this.listaDeAtletas[i] != null; i++){
            this.listaDeAtletas[i].exibirDetalhes();
        }
    }
}
