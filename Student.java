package placement;
import java.util.Scanner;
public class Student {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
        System.out.println("Enter student name:");
        String name=sc.nextLine();
        System.out.println("Enter student roll number:");
        int roll=sc.nextInt();
        System.out.println("Enter Gender:");
        String gender=sc.next();
        System.out.println("Enter age:");
        int age=sc.nextInt();
        System.out.println("Enter percentage:");
        float percentage=sc.nextFloat();
        System.out.println("Enter Grade:");
        char grade=sc.next().charAt(0);

        System.out.println("------STUDENT DETAILS-----");
        System.out.println("Name:"+name);
        System.out.println("Roll no:"+roll);
        System.out.println("Gender:"+gender);
        System.out.println("Age:"+age);
        System.out.println("Percentage:"+percentage);
        System.out.println("Grade:"+grade);


	}

}
