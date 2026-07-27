//BASIC 1
/*class Main{
    public static void main(String[] args){
        double BasicSalary=50000.0;
        double Bonus=10000.0;
        double GrossSalary,tax,NetSalary;
        GrossSalary=BasicSalary+Bonus;
        tax=0.1*GrossSalary;
        NetSalary=GrossSalary-tax;
        System.out.println("Basic Salary: "+BasicSalary);
        System.out.println("Bonus: "+Bonus);
        System.out.println("Gross Salary: "+GrossSalary);
        System.out.println("Tax: "+tax);
        System.out.println("Net Salary: "+NetSalary);  
    } */

//BASIC 2
/*
import java.util.Scanner;
class Main{
    public static void main( String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter your name:");
        String name=sc.nextLine();
        System.out.println("Enter your age:");
        int age=sc.nextInt();
        System.out.println("Hello "+name);
        System.out.println("You are "+age+" years old.");
        sc.close();
    }
}
*/
//BASIC 3
/*import java.util.Scanner;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Student's marks: ");
        double marks=sc.nextDouble();
        boolean passed,failed,perfectScore;
        passed = marks >= 40;
        failed = marks <40;
        perfectScore = marks ==100;
        System.out.println("Passed: "+passed);
        System.out.println("failed: "+failed);
        System.out.println("perfect Score:"+perfectScore);
        sc.close();
    }
}*/

