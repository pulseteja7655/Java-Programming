package programs;

public class Reverse_of_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String Name="WaterMelon";
		String Rev="";
		
		System.out.println("The orginal String:"+Name);
		
		for(int i=Name.length()-1;i>=0;i--)
		{
			Rev=Rev+Name.charAt(i);
			
		}
		System.out.println("The Reverse of String :"+Rev);
	}
	

}
