package Ex04;

import static Ex04.Acabamento.*;
import static Ex04.Tipo.*;

public class Imovel {
    private String rua;
    private String numeroPorta;
    private String cidade;
    private Tipo tipo;
    private Acabamento acabamento;
    private double areatotal;
    private int numeroQuartos;

    private int numeroCasasDeBanho;
    private double areaPiscina;

    public Imovel(String rua, String numeroPorta, String cidade, Tipo tipo, Acabamento acabamento, int numeroQuartos, int numeroCasasDeBanho, double areaTotal, double areaPiscina){
        this.rua = rua;
        this.numeroPorta = numeroPorta;
        this.cidade = cidade;
        this.tipo = tipo;
        this.acabamento = acabamento;
        this.numeroQuartos = numeroQuartos;
        this.numeroCasasDeBanho = numeroCasasDeBanho;
        this.areatotal = areaTotal;
        this.areaPiscina = areaPiscina;
    }

    public void exibirDetalhes(){
        System.out.println("Rua: " + this.rua + " | " + " Numero da porta: " + this.numeroPorta +
                           " | " + " Cidade: " + this.cidade + " | " + " Tipo: " + this.tipo +
                           " | " + this.acabamento + " | " + " Numero de Quartos " + " | " + this.numeroQuartos +
                           " | " + " Numero de casas de banho: " + this.numeroCasasDeBanho + " | " + "Area total: " +
                           this.areatotal + " | " + " Area piscina: " + this.areaPiscina);
    }

    public void setAcabamento(Acabamento acabamento){
        this.acabamento = acabamento;
    }
    public double calcularValor(){

        double multiplier = 1.0, priceArea = 0;
        double priceAreaPiscina = 1000 * this.areaPiscina;
        boolean isApartment = false;
        boolean isHome = false;
        boolean isMansion = false;
        if(this.tipo.equals(APARTAMENTO)) isApartment = true;
        if(this.tipo.equals(CASA)) isHome = true;
        if(this.tipo.equals(MANSAO)) isMansion = true;

        if(isApartment) priceArea = this.areatotal * 1000;
        if(isHome) priceArea = this.areatotal * 3000;
        if(isMansion) priceArea = this.areatotal * 5000;

        if(this.acabamento.equals(PARA_RESTAURO)) multiplier = 0.50;
        if(this.acabamento.equals(USADA)) multiplier = 0.90;
        if(this.acabamento.equals(NOVA_COM_ALTO_ACABAMENTO)) multiplier = 1.25;

        return (priceArea + (this.numeroQuartos * 7500) + (this.numeroCasasDeBanho * 10500) + priceAreaPiscina) * multiplier;

    }

    public Imovel comparacao(Imovel outroImovel){
        if(this.calcularValor() > outroImovel.calcularValor()) return this;
        else if(outroImovel.calcularValor() > this.calcularValor()) return outroImovel;
        else return null;

    }

}
