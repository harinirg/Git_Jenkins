package jenkins;
import java.util.*;
public class NaturalNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=scan.nextInt();
		for(int i=1;i<=n;i++) {
			System.out.print(i+" ");
		}
		scan.close();
	}

}
