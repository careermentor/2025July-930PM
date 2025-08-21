package oopsConcept;

public class QA2 extends QA1
{

	int x = 100;
	
	public void printX()
	{
		final int x = 200;
		//x=300;
		System.out.println(x);
		System.out.println(this.x);
		System.out.println(super.x);
		
		super.sum(20, 30);
	}

	public void sum(int a, int b)
	{
		int c = a*a + b*b;
		System.out.println("sum of a&b: " + c);
	}
	
	public void subs(int a, int b)
	{
		int c = a-b;
		System.out.println("substraction of a&b: " + c);
	}
	
	public static void main(String[] args)
	{
	
		QA2 q2 = new QA2();
		q2.printX();
		
		q2.sum(20, 30);
		
		/*
		q2.subs(20, 30);
		
		
		q2.sum(20, 30);
		
		DemoEncapsulation de = new DemoEncapsulation();

		System.out.println(de.getAge());
		
		System.out.println(de.getName());

		q2.qa1im();
		*/
		
	}


	public void qa1im() {
		System.out.println("QA1I method");
		
	}
}
