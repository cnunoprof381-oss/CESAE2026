package Ex04;

public class Circulo {

    String cor;
    double raio;

    final double pi = Math.PI;

    public Circulo(String cor, double raio){
        this.cor = cor;
        this.raio = raio;
    }

    public void setCor(String cor){
        this.cor = cor;
    }

    public void setRaio(double raio){
        this.raio = raio;
    }

    public double getArea(){
        return pi * (raio * raio);
    }

    public double getPerimetro(){
        return 2 * (pi * raio);
    }
}
