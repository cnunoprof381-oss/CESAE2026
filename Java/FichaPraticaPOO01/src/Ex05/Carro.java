package Ex05;

public class Carro {
    String marca;
    String modelo;
    String cor;
    String anoFabrico;

    public Carro(String marca, String modelo, String cor, String anoFabrico) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.anoFabrico = anoFabrico;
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
        System.out.println("O " + this.marca + " " + this.modelo + " " + this.cor + " esta ligado");
    }
}
