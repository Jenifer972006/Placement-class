package placement;
import java.util.regex.*;
import java.util.*;
public class String5phone {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the mobile number:");
		String s=sc.next();
		if(s.matches("[0-9]{10}")) {
			System.out.println("t's a valid mobile number");
			
		}
		else {
			System.out.println("not a valid mobile number");
		}

	}

}
