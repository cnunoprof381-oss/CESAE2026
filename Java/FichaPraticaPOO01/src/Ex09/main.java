package Ex09;

public class main {

    public static void main(String[] args) {
        Funcionario escravo = new Funcionario("Nabo", "nabo@nabice.com", "Limpezas", 900);
        System.out.println("Nome: " + escravo.getNome() + "\nEmail: " + escravo.getEmail() + "\nDepartamento: " + escravo.getDepartamento() + "\nSalario: " + escravo.getSalario());
        escravo.aumentoSalario(25);
        System.out.println("Nome: " + escravo.getNome() + "\nEmail: " + escravo.getEmail() + "\nDepartamento: " + escravo.getDepartamento() + "\nSalario: " + escravo.getSalario());

    }
}
