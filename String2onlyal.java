package placement;
import java .util.Scanner;
import java.util.regex.*;
public class String2onlyal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String:");
		String s=sc.next();
		if(s.matches("[a-zA-Z]+")) {
			System.out.println("its a string");
		}
		else {
			System.out.println("Not a string");
		}

	}

}
