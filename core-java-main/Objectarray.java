/* Array of objects */

//YEAR used in Stud class is a static variable.

import java.util.*;


public class Objectarray {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of students : ");
        Stud students[] = new Stud[sc.nextInt()];

        for(int i=0;i<students.length;i++){
            Stud s = new Stud();
            System.out.println("Enter student " + (i+1) + " rollno : ");
            s.rollno = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter student " + (i+1) + " name : ");
            s.name = sc.nextLine();
            System.out.println("Enter student " + (i+1) + " marks : ");
            s.marks = sc.nextInt();
            //Stud.year = "Final";
            students[i] = s;
        }
        for(int i=0;i<students.length;i++){
            students[i].show();
        }

        Stud s1 = new Stud();
        s1.show();

        sc.close();
    }    
}

class Stud{
    int rollno;
    String name;
    int marks;
    static String year;

    static{
        year = "final";
    }

    public void show(){
        System.out.println(rollno + " : " + name + " : " + marks  + " : " + year );
    }

    public Stud(){      /* Constructor --> It is used to give default values when a class is created. Example is checked by using no. of students as 0*/
        rollno = 0;
        name = "None";
        marks = 0;
    }

}






/*
public class Objectarray {
    public static void main(String [] args){
        Student s1 = new Student();
        s1.rollno = 1;
        s1.name = "Chethan";
        s1.marks = 90;

        Student s2 = new Student();
        s2.rollno = 2;
        s2.name = "Sai";
        s2.marks = 96;

        Student  s3 = new Student();
        s3.rollno = 3;
        s3.name = "Chandimal";
        s3.marks = 78;

        Student students[] = new Student[3];
        students[0]= s1;
        students[1] = s2;
        students[2] = s3;

        for(Student stud : students){
            System.out.println(stud.rollno + " : " + stud.name);
        }

        s3.show();

        // for(int i=0; i<students.length; i++){
        //     System.out.println(students[i].rollno + " : " + students[i].name);
        // }
    }
}

class Student{
    int rollno;
    String name;
    int marks;

    public void show(){
        System.out.println(rollno + " : " + name + " : " + marks);
    }
}

*/



/*
 

import java.util.*;

class Student{
    int rollno;
    int marks;
}


public class Main
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    Student students[] = new Student[4];
	    
	    for(int i=0;i<students.length;i++){
            Student s1 = new Student();
	        s1.rollno = sc.nextInt();
	        s1.marks = sc.nextInt();
            students[i] = s1;
	    }
	    
	    for(int i=0;i<students.length;i++){
	        System.out.println(students[i].rollno + " : " + students[i].marks);
	    }
	}
}



 */