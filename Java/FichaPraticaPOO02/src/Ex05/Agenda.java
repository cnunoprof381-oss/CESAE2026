package Ex05;

public class Agenda {

    int anoCricao = 2025;
    Pessoa[] listaDeContatos;

    public Agenda(int size){
        this.listaDeContatos = new Pessoa[size];
    }

    public void adicionarPessoa(Pessoa pessoa){
        for(int i = 0; i < this.listaDeContatos.length; i++){
            if(listaDeContatos[i] == null){
                this.listaDeContatos[i] = pessoa;
                return;
            }
        }
    }

    public void pesquisaCidade(String cidadePesquisa){
        for(int i = 0; i < this.listaDeContatos.length && listaDeContatos[i] != null; i++){
            if(this.listaDeContatos[i].getCidade().equalsIgnoreCase(cidadePesquisa)) this.listaDeContatos[i].exibirDetalhes();
        }
    }

    public void listarContatos(){
        for(int i = 0; i < this.listaDeContatos.length; i++){
            if (this.listaDeContatos[i] != null){
                this.listaDeContatos[i].exibirDetalhes();
            }
        }
    }
}
