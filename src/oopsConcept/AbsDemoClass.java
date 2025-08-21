package oopsConcept;

public abstract class AbsDemoClass 
{

	
	public void m1()
	{
		System.out.println("this is concrete method");

		final int x = 100;
		//x=200;
	}
	
	public abstract void m2();
	
	public static void main(String[] args)
	{
		//AbsDemoClass ac = new AbsDemoClass();
		//ac.m1();

	}

}
