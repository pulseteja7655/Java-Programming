package programs;

public class Revrese_of_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num=12345;
		int rev=0;
		
		while(num!=0)
		{
			int digit= num % 10;
			rev=rev*10+digit;
			num=num/10;
		}

		System.out.println("The revrese of number:"+rev);
	}

}
