package Ex01;

public class Carro {

    private String marca;
    private String modelo;
    private String cor;
    private String anoFabrico;

    double consumoLitros100km;

    int idade;

    private Combustivel tipoCombustivel;

    int potencia;

    int cilindrada;

    public Carro(String marca, String modelo, String cor, String anoFabrico, int cilindrada, int idade, Combustivel tipoCombustivel, int potencia, double consumoLitros100km) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.anoFabrico = anoFabrico;
        this.cilindrada = cilindrada;
        this.idade = idade;
        this.tipoCombustivel = tipoCombustivel;
        this.potencia = potencia;
        this.consumoLitros100km = consumoLitros100km;
    }
    public Combustivel getTipoCombustivel() {
        return tipoCombustivel;
    }

    public void setTipoCombustivel(Combustivel tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    public double getConsumoLitros100km() {
        return consumoLitros100km;
    }

    public void setConsumoLitros100km(double consumoLitros100km) {
        this.consumoLitros100km = consumoLitros100km;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getCor() {
        return cor;
    }

    public String getAnoFabrico() {
        return anoFabrico;
    }

    public void isOn(){
        if(this.idade >= 30){
            switch (this.tipoCombustivel) {
                case DIESEL ->
                        System.out.println("Deita um pouco de fumo.... custa a pegar....O carro está ligado!!!!");
                case GASOLINA, GPL -> System.out.println("Custa a pegar... O carro esta ligado!");
            }
        }else{
            if(this.potencia >= 250) System.out.println("O carro esta ligado! VRUUUUUUUUUUUM!");
            else System.out.println("O carro esta ligado! vruuuuuuuuuuuum!");
        }
    }

    public Carro corrida(Carro adversario){
        
        if(this.potencia > adversario.potencia) return this;
        else if(adversario.potencia > this.potencia) return adversario;
        else if(this.cilindrada > adversario.cilindrada) return this;
        else if(adversario.cilindrada > this.cilindrada) return adversario;
        else if(this.idade > adversario.idade) return this;
        else if(adversario.idade > this.idade) return adversario;
        else return null;
    }

    public void exibirDetalhes(){
        System.out.println(this.marca + " | " +
                           this.modelo + " | " +
                           this.cor + " | " +
                           this.anoFabrico + " | " +
                           this.potencia + " | " +
                           this.cilindrada + " | " +
                           this.tipoCombustivel + " | " +
                           this.idade);
    }

    public void calcularConsumo(double distancia){
        System.out.println((this.consumoLitros100km * distancia/ 100) + "L");
    }

}
