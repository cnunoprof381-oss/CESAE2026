package Ex05;

public class Main {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa("Daniel", 25, "Vila Nova de Gaia", "blablabla@gmail.com", "9164234");
        Pessoa pessoa2 = new Pessoa("Manel", 65, "Vila Nova de Sande", "blablabla@gmail.com", "9165243");
        Pessoa pessoa3 = new Pessoa("To", 23, "Vila Nova de Gaia", "blablabla@gmail.com", "91962139");
        Pessoa pessoa4 = new Pessoa("Quim", 50, "Vila Nova de Gaia", "blablabla@gmail.com", "92223529");
        Pessoa pessoa5 = new Pessoa("Ze", 30, "Vila Nova de Gaia", "blablabla@gmail.com", "916922311");
        Pessoa pessoa6 = new Pessoa("Jocas", 21, "Vila Nova de Gaia", "blablabla@gmail.com", "91324969");
        Agenda agenda = new Agenda(10);
        agenda.adicionarPessoa(pessoa1);
        agenda.adicionarPessoa(pessoa2);
        agenda.adicionarPessoa(pessoa3);
        agenda.adicionarPessoa(pessoa4);
        agenda.adicionarPessoa(pessoa5);
        agenda.adicionarPessoa(pessoa6);
        agenda.listarContatos();
        agenda.pesquisaCidade("Vila nova de sande");

    }
}
