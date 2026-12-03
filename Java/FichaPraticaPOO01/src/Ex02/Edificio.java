package Ex02;

public class Edificio {
    String nome;
    String cidade;
    String rua;
    String cor;
    int andares;
    boolean temGaragens;

    public Edificio(String nome, String cidade, String rua, String cor, int andares, boolean temGaragens) {
        this.nome = nome;
        this.cidade = cidade;
        this.rua = rua;
        this.cor = cor;
        this.andares = andares;
        this.temGaragens = temGaragens;
    }

    public String getNome(){
        return this.nome;
    }

    public String getCidade(){
        return this.cidade;
    }

    public String getCor(){
        return this.cor;
    }

    public int getAndares(){
        return this.andares;
    }
    public String getRua(){
        return this.rua;
    }

    public boolean hasGaragens(){
        return this.temGaragens;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setRua(String rua){
        this.rua = rua;
    }
     public void setCor(String cor){
        this.cor = cor;
     }
     public void setCidade(String cidade){
        this.cidade = cidade;
     }
     public void setAndares(int andares){
        this.andares = andares;
     }

     public void hasGaragens(boolean temGaragens){
        this.temGaragens = temGaragens;
     }

}
