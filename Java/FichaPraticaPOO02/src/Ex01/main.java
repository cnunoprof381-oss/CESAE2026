package Ex01;

import static Ex01.Combustivel.*;

public class main {

    public static void main(String[] args) {
        Carro carro1 = new Carro("BMW", "X5", "Branco", "2020", 500000, 1, GASOLINA, 100, 200);
        Carro carro2 = new Carro("SEAT", "IBIZA", "Preto", "2000", 50212, 100, DIESEL, 120, 500);
        Carro carro3 = new Carro("TESLA", "X5", "Branco", "2020", 5, 1, GASOLINA, 0, 20000);
        Carro carro4 = new Carro("Ferrari", "F80", "Vermelho", "2020", 10000000, 0, GASOLINA, 300, 20000);
        carro1.isOn();
        carro2.isOn();
        carro3.isOn();
        Carro winner1 = carro1.corrida(carro2);
        winner1.exibirDetalhes();
        Carro winner2 = carro2.corrida(carro4);
        winner2.exibirDetalhes();
        Carro bigWin = winner1.corrida(winner2);
        bigWin.exibirDetalhes();
        bigWin.calcularConsumo(65);
    }

}
