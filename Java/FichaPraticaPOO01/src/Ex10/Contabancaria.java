package Ex10;

import java.util.Scanner;

public class Contabancaria {
    private String iban;
    private String titular;
    private double saldo = 0;

    public Contabancaria(String iban, String titular) {
        this.iban = iban;
        this.titular = titular;
    }

    public String getIban() {
        return iban;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double num) {
        this.saldo += num;
        System.out.println(num + " depositados" + this.iban);
    }

    public void levantar(double num) {
        if (this.saldo - num < 0) {
            System.out.println("Saldo indisponível na conta " + this.iban + " para executar o levatamento");
        } else {
            this.saldo -= num;
            System.out.println("Levantamento executado. Saldo restante: " + this.saldo + "€");
        }
    }

    public void transferencia(Contabancaria destino, double valor) {

        if (this.saldo - valor < 0) System.out.println("Saldo insuficiente para a transferência");
        else {
            this.saldo -= valor;
            destino.saldo += valor;
            System.out.println(valor + " serão transferidos da conta " + this.iban + " para a conta " + destino.iban);

        }
    }
}
