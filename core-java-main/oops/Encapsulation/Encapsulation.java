/* Encapsulation with private setters and getters */ 

// We can give our own name for seters ad getters. But it will be difficult to remember and use.

package oops.Encapsulation;

import java.util.*;

public class Encapsulation {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println();
        System.out.println("Enter no. of students : ");
        Student s[] = new Student[sc.nextInt()];
        for(int i=0;i<s.length;i++){
            Student a = new Student();
            System.out.println("Enter student roll number : ");
            a.setRollno(sc.nextInt());
            sc.nextLine();
            System.out.println("Enter student name : ");
            a.setName(sc.nextLine());
            s[i] = a;
        }
        for(int i=0;i<s.length;i++){
            System.out.println();
            System.out.println(s[i].getRollno() + " : " + s[i].getName());
            System.out.println();

        }
        sc.close();
    }
}

class Student{
    private int rollno;
    private String name;

    public void setRollno(int i){
        //rollno = i;
        this.rollno = i;
    }
    public void setName(String n){
        //name = n;
        this.name = n;
    }
    public int getRollno(){
        return rollno;
    }
    public String getName(){
        return name;
    }
}
