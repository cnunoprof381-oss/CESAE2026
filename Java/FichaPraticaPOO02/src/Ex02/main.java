package Ex02;

public class main {
    public static void main(String[] args) {
        Contabancaria conta1 = new Contabancaria("212131245", "Zé");
        Contabancaria conta2 = new Contabancaria("412412314", "Antonio");
        Contabancaria conta3 = new Contabancaria("823194321", "Manel");
        conta1.depositar(10000);
        conta2.depositar(10000);
        conta3.depositar(10000);
        conta1.pedirEmprestimo(9000);
        conta2.pedirEmprestimo(4000);
        conta2.amortizarEmprestimo(4000);
        conta2.exibirDetalhes();
    }
}
