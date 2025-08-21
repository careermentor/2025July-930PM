package org.wipro.auto.fb.testdatagenerator;

import org.testng.annotations.DataProvider;

public class TestData_Generator 
{

	@DataProvider(name="userdata")
	public Object[][] testdata()
	{
		//String data1 = "user1";
		//Object[] data2 = {"user1","pass1"};  //1-D array
		
		Object[][] data3 = {{"user1","pass1"},{"user2","pass2"},{"user3","pass3"}};  //2-D array
		
		return data3;
	}
	
	@DataProvider(name="userdata_su")
	public Object[][] testdata_su()
	{
		//String data1 = "user1";
		//Object[] data2 = {"user1","pass1"};  //1-D array
		
		Object[][] data3 = {{"john","15","secret1"},{"David","16","Secret2"},{"Lee","17","Secret3"}};  //2-D array
		
		return data3;
	}
}
