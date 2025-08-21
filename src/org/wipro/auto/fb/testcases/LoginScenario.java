package org.wipro.auto.fb.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.wipro.auto.fb.base.InitaiteBrowser;
import org.wipro.auto.fb.pages.LoginPage_PF;

public class LoginScenario extends InitaiteBrowser
{

	@Test
	public void tc01_validate_valid_login_func() throws Exception
	{
		LoginPage_PF login = new LoginPage_PF(driver);
		
		login.enter_username("user1");
		login.enter_password("pass1");
		login.click_loginbttn();
		
		//because "this.driver" is null
		
		Assert.assertEquals(driver.getTitle(), "Facebook");
	}
	
}
