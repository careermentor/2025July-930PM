package org.wipro.auto.fb.testcases;

import org.testng.annotations.Test;
import org.wipro.auto.fb.base.InitaiteBrowser;
import org.wipro.auto.fb.pages.SignupPage;

public class SignupScenario extends InitaiteBrowser
{

	@Test
	public void tc02_validate_valid_signup_func() throws Exception
	{
		SignupPage sign = new SignupPage(driver);
		
		sign.click_createnewaccount_bttn();
		sign.enter_first_name("John");
		sign.select_dob_day("14");
		sign.click_gen_male_radiobttn();
		sign.enter_username_name("Secret1");
	}
	
}
