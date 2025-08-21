package org.wipro.auto.fb.testcases;

import org.testng.annotations.Test;
import org.wipro.auto.fb.base.InitaiteBrowser;
import org.wipro.auto.fb.pages.LoginPage_PF;
import org.wipro.auto.fb.testdatagenerator.TestData_Generator;

public class LoginScenario_DDF extends InitaiteBrowser
{

	@Test(dataProvider = "userdata", dataProviderClass=TestData_Generator.class )
	public void tc01_validate_valid_login_func(String username, String password) throws Exception
	{
		LoginPage_PF login = new LoginPage_PF(driver);
		
		login.enter_username(username);
		login.enter_password(password);
		login.click_loginbttn();
		
		
	}
	
	
}
