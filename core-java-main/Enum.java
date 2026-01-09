
public class Enum {
    public static void main(String [] args){
        Status s = Status.Success;
        System.out.println(s + " : " + s.ordinal() + "\n");

        Status []status = Status.values();

        for(Status n : status){
            System.out.println(n + " : " + n.ordinal());
        }

        boolean b = (s.toString()).equalsIgnoreCase(status[4].toString());
        System.out.println("Status : " + s + " equals " +  " string : " + status[4].toString() + " is " + b);

        Laptop lap = Laptop.hp;
        System.out.println("\nLaptop ----> " + lap + "\nBefore Price ----> " + lap.getPrice());

        lap.setPrice(70000);
        System.out.println("\nLaptop ----> " + lap + "\nUpdated Price ----> " + lap.getPrice());



        for(Laptop m : Laptop.values()){
            
        System.out.println("\nLaptop ----> " + m + "\nPrice ----> " + m.getPrice());
        }
    } 
}

enum Status{
    Running, Failed, Pending, Success, success;
}

enum Laptop{
    hp(50000), dell(45000), macbook(150000), jio;

    private int price;
    private Laptop(int price){
        this.price = price;
    }
    private Laptop(){
        price = 25000;
    }

    public int getPrice(){
        return this.price;
    }
    public void setPrice(int price){
        this.price = price;
    }
}
