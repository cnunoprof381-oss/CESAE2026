package Ex04;

import static Ex04.Acabamento.*;
import static Ex04.Tipo.*;

public class main {
    public static void main(String[] args) {
        Imovel imovel1 = new Imovel("Cu de judas", "666", "???" , APARTAMENTO, PARA_RESTAURO, 1, 1, 1000, 0);
        Imovel imovel2 = new Imovel("Hollywood Boulevard", "123", "Los Angeles" , MANSAO, NOVA_COM_ALTO_ACABAMENTO, 10, 10, 100000, 100);
        imovel1.exibirDetalhes();
        Imovel winner = imovel1.comparacao(imovel2);
        winner.exibirDetalhes();

    }
}
