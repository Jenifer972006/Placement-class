package placement;
import java.util.Scanner;
import java.util.regex.*;
public class String1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		String s=sc.next();
		if(s.matches("[0-9]+")){
			System.out.println("it is digit");
		}
		else {
			System.out.println("Not a digit");
		}

	}

}
