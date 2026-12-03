package Ex09;

public class Funcionario {

    String nome;
    String email;
    String departamento;
    double salario;

    public Funcionario(String nome, String email, String departamento, double salario){

        this.nome = nome;
        this.email = email;
        this.departamento = departamento;
        this.salario = salario;
    }

    public String getNome(){
        return this.nome;
    }
    public String getEmail(){
        return this.email;
    }

    public String getDepartamento(){
        return this.departamento;
    }

    public double getSalario(){
        return this.salario;
    }

    public void setSalario(double salario){
        this.salario = salario;
    }

    public void aumentoSalario(double increase){
        double temp = this.salario;
        increase /= 100;
        this.salario *= (1 + increase);
        System.out.println("Aumento de " + temp + " para " + this.salario);
    }
}
