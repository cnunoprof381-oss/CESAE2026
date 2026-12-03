package Ex05;

public class main {
    public static void main(String[] args) {
        Carro bmw = new Carro("BMW", "X5", "branco", "2050");
        Carro seat = new Carro("Seat", "Ibiza", "vermelho", "2040");
        seat.isOn();
        bmw.isOn();
    }
}
