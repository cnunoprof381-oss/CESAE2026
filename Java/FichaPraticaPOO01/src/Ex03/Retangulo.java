package Ex03;

public class Retangulo {

    private String cor;
    private double largura;
    private double altura;

    public Retangulo(String cor, double largura, double altura){
        this.cor = cor;
        this.largura = largura;
        this.altura = altura;
    }

    public void setCor(String cor){
        this.cor = cor;
    }

    public void getLargura(double largura){
        this.largura = largura;
    }

    public void getAltura(double altura){
        this.altura = altura;
    }

    public double getPerimetro(){
        return (this.altura + this.largura) * 2;
    }

    public double getArea(){
        return this.altura * this.largura;
    }
}
