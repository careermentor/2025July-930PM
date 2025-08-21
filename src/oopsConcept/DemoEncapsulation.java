package oopsConcept;

public class DemoEncapsulation 
{

	private int age = 40;
	
	private String name = "Santosh";
	
	public String getName() {
		return name;
	}

	public void setName(String name)
	{
		this.name = name;
	}

	/*
	public void printAge()
	{
		System.out.println(age);
	}
*/
	public static void main(String[] args) {
		
		DemoEncapsulation de = new DemoEncapsulation();

		System.out.println(de.getAge());
		
	}

	public int getAge() 
	{
		return age;
	}

	public void setAge(int age)
	{
		this.age = age;
	}
	
}
