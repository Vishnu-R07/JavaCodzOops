/*
Construcotr -- Default values.
Constructor ->  same as methods but it won't return any value.
                It is used to give default values.
            Constructor name should be same as class name with additionally open brackets-().
            Ex : Construct() in the below code.
                It can also be used to connect to database.

        In this below code we used two constructors with same name but different format
                --> 1 for default values
                --> 2 for parameterized values

 */


import java.util.*;


public class Constructor {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        Construct c = new Construct();
        // System.out.println("Enter employee number : ");
        // c.setNo(sc.nextInt());
        // sc.nextLine();
        // System.out.println("Enter employee name : ");
        // c.setName(sc.nextLine());
        System.out.println("Enter employee number : ");
        int no = sc.nextInt();
        sc.nextLine();  

        System.out.println("Enter employee name : ");
        String name = sc.nextLine();
        Construct c1 = new Construct(no, name);
        System.out.println(c.getNo() + " : " + c.getName());
        System.out.println(c1.getNo() + " : " + c1.getName());
        
        sc.close();
    }
}


class Construct{
    private int no;
    private String name;

    public Construct(){     //default constructor
        no = 0;
        name = "Nothing";
    }

    public Construct(int no, String name){      //parameterized constructor --> to give own values using construcor
        this.no = no;
        this.name = name;
    }

    public int getNo(){
        return this.no;
    }
    public void setNo(int i){
        this.no = i;
    }
    public String getName(){
        return this.name;
    }
    public void setName(String n){
        this.name = n;
    }
}

