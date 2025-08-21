package firstPkg;

 public class FirstClass
{

	int a = 10;  //global variable
	float b = 10.5f;
	char c = 'X';
	String d = "Java";
	boolean e = true;	
	
	public String loc = "Hyderabad";
	
	 public void printValues()
	{
		a =30;
		
		int a = 20;  //local variable
		 a=50;
		 
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		System.out.println(e);
		
	}
	
	public void printLoc()
	{
		System.out.println(loc);
		System.out.println(a);
	}
	
	public static void main(String[] args) 
	{
		FirstClass fc = new FirstClass();
		
		fc.printValues();
		fc.printLoc();

		System.out.println(fc.loc);
	}
	
	
}
