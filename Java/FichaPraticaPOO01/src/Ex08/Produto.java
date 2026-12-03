package Ex08;

public class Produto {

    private String name;
    private double price;
    private int stk = 0;

    public Produto(String name, double price){
        this.name = name;
        this.price = price;
    }

    public String getName(){
        return this.name;
    }

    public double getPrice(){
        return this.price;
    }

    public int getStk(){
        return this.stk;
    }
    public void setPrice(double price){
        this.price = price;
    }

    public void adquireSTK(int increment){
        double temp = this.stk;
        this.stk += increment;
        System.out.println("The stock of " + this.name + "increased from " + temp + " to " + this.stk);
    }

    public void sellProduct(int qtd){
        if(this.stk - qtd < 0) System.out.println("Sorry, but currently we don't have enough stock.");
        else{
            this.stk -= qtd;
            System.out.println("Sale successful. Current stock of " + this.name + ": " + this.stk);
        }
    }
}
