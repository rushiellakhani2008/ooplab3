package lab3;

public class mobile {
    public String model;
    public String brand;
    public Double price;

    mobile(){
        model="NULL";
        brand="NULL";
        price=0.0;
    }
    mobile(String brand,String model, Double price){
        this.model=model;
        this.brand=brand;
        this.price=price;
    }

    void display(){
        System.out.println("Brand: "+brand);
        System.out.println("Model: "+model);
        System.out.println("Price: "+price);
    }

    static void main(String[] args) {
        mobile m1=new mobile();
        m1.display();
        mobile m2=new mobile("Samsung","s25",25.500);
        mobile m3=new mobile("Apple","iphone17",15.360);
        m2.display();
        m3.display();
    }
}
