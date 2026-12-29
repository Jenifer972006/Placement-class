package placement;
import java.util.*;
public class String4speacial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string:");
		String s=sc.next();
		int count=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(!Character.isLetterOrDigit(ch) && !Character.isWhitespace(ch)) {
				count++;
				
			}
		}
		System.out.println(count);
		

	}

}
