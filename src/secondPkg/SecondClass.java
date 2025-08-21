package secondPkg;

import firstPkg.FirstClass;

public class SecondClass 
{

	public static void main(String[] args)
	{
		int a = 20;
		System.out.println(a);
		
	FirstClass fc = new FirstClass();
		
		fc.printValues();

		System.out.println(fc.loc);

	}

}
