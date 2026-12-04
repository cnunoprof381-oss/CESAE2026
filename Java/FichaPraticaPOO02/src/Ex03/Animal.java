package Ex03;

public class Animal {

    private String nome;
    private String especie;
    private String paisOrigem;
    private double peso;
    private String [] alimentacao;

    private Reino reino;

    public Animal(String nome, String especie, String paisOrigem, double peso, int numAlimento, Reino reino){
        this.nome = nome;
        this.especie = especie;
        this.paisOrigem = paisOrigem;
        this.peso = peso;
        this.alimentacao = new String[numAlimento];
        this.reino = reino;
    }

    public void addAlimentacao(String[] a){
        for(int i = 0; i < this.alimentacao.length; i++){
            this.alimentacao[i] = a[i];
        }
    }
    public String getNome() {
        return nome;
    }

    public String getEspecie() {
        return especie;
    }

    public String getPaisOrigem() {
        return paisOrigem;
    }

    public double getPeso() {
        return peso;
    }

    public String[] getAlimentacao() {
        return alimentacao;
    }

    public void exibirDetalhes(){
        System.out.println("Nome: " + this.nome + " | " + "Especie: " + this.especie +
                           "Pais de Origem: " + this.paisOrigem + "Peso: " + this.peso + " Alimentação: ");
        for(int i = 0; i < this.alimentacao.length; i++){
            System.out.print(this.alimentacao[i] + " ");
        }
        System.out.println();
    }

    public void fazerBarulho(){
        switch(this.reino){
            case MAMÍFERO -> System.out.println("Tinoninoni");
            case ANFÍBIO -> System.out.println(" Brrrrrr");
            case AVE -> System.out.println("Kwak Kwak");
            case PEIXE -> System.out.println("Blub Blub Splash");
            case RÉPTIL -> System.out.println("Psssssss");
        }
    }

    public void comer(String alimento){
        boolean foodExists = false;
        for(int i = 0; i < this.alimentacao.length && !foodExists; i++){
            if(alimento.equalsIgnoreCase(this.alimentacao[i])) foodExists = true;
        }
        if(foodExists){
            this.peso++;
            fazerBarulho();
            System.out.println("O " + this.especie + " " + this.nome + " comeu o " + alimento);
        }else System.out.println("O " + this.especie + " " + this.nome + " não comeu o " + alimento);
    }
}
