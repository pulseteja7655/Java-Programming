package programs;

public class CountEvenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr= {10,20,25,35,45,55,60};
		
		int evenCount=0;
		int oddCount=0;
		
		for(int num:arr)
		{
			if(num%2==0)
			{
				evenCount++;
			}
			else {
				oddCount++;
			}
		}
		System.out.println("The count of Even numbers:"+evenCount);
		System.out.println("The count of Odd numbers:"+oddCount);
	}

}
