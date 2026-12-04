package Ex02;

public class Contabancaria {
    private String iban;
    private String titular;
    private double saldo = 0;

    private String anoAbertura = "2025";

    private double margem = 0.5;

    private double divida = 0;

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

    public void pedirEmprestimo(double valor){

        double limit = this.saldo * this.margem;
        boolean exceedsLimit = false, hasDebt = false;
        if(limit < valor) exceedsLimit = true;
        if(this.divida > 0) hasDebt = true;
        if(!exceedsLimit && !hasDebt){
            this.saldo += valor;
            this.divida += valor;
            System.out.println("Pedido realizado com sucesso, saldo atual: " + this.saldo +
                               "Divida atual: " + this.divida);

        }
        if(exceedsLimit && !hasDebt) System.out.println("Pedido não realizado pois o valor excede a sua margem de emprestimo");
        if(hasDebt && !exceedsLimit) System.out.println("Pedido não realizado pois ja tem divida");
        if(hasDebt && exceedsLimit) System.out.println("Pedido não realizado pois ja tem divida e o valor excede a margem de emprestimo");

    }

    public void amortizarEmprestimo(double valor){
        boolean isEqual = false;
        if(valor == this.divida) isEqual = true;
        if(valor > this.divida){
            this.divida = 0;
            this.saldo += valor - this.divida;
            System.out.println("Divida liquidada. Valor restante, " + (valor - this.divida) + " foi adicionado ao seu saldo");
        }
        else{
            this.divida -= valor;
            if(!isEqual)System.out.println("A sua divida foi amortizada em " + valor + " divida restante " + this.divida);
            if(isEqual) System.out.println("Divida liquidada.");
        }
    }

    public void exibirDetalhes(){
        System.out.println("Iban: " + this.iban + " | " + "Titular: " +this.titular + " | " +
                           "Saldo: " + this.saldo + " | " + "Divida: " + this.divida + " | " +
                           "Margem de emprestimo: " + (this.margem * 100) + "%");
    }
}
