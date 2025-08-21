package firstPkg;

public class Calculations
{

	
	public Calculations()
	{
		System.out.println("this is constructor");
		int a = 20;
		int b = 30;
		int c = a+b;
		System.out.println("This is sum of a&b: " + c);
	} 
	
	public Calculations(int a, int b)
	{
		int c = a+b;
		System.out.println("this is addition of a&b: " + c);
		
	}
	
	public int sum()
	{
		int a = 20;
		int b = 30;
		int c = a+b;
		System.out.println("This is sum of a&b: " + c);
		return c;
		
	}
	
	public int sum(int a)
	{
		a = 20;
		int b = 30;
		int c = a+b;
		System.out.println("This is sum of a&b: " + c);
		return c;
		
	}
	
	
	
	public int add(int a, int b)
	{
		int c = a+b;
		System.out.println("this is addition of a&b: " + c);
		return c;
	}
	
	
	public static void main(String name)
	{
		name = "Java";
		System.out.println(name);
	}
	
	
	public static void main(String[] args)
	{
	
		Calculations cal1 = new Calculations();
		
		Calculations cal2 = new Calculations(20, 30);
		
		cal2.sum(); 
		
		cal2.add(50, 60);
		
		
		cal1.main("Selenium");
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
