package Ex10;

public class main {
    public static void main(String[] args) {
        Contabancaria conta1 = new Contabancaria("1234567", "Zé manel");
        Contabancaria conta2 = new Contabancaria("7654321", "Manel Zé");
        Contabancaria conta3 = new Contabancaria("5423435", "Tó");
        conta1.depositar(100000);
        conta2.depositar(2012);
        conta3.depositar(100000000);
        conta1.levantar(1000);
        conta2.levantar(10000);
        conta1.transferencia(conta2, 5000000);
        conta2.transferencia(conta1, 2012);

    }
}
