package org.wipro.auto.fb.testcases;

import org.testng.annotations.Test;
import org.wipro.auto.fb.base.InitaiteBrowser;
import org.wipro.auto.fb.pages.SignupPage;
import org.wipro.auto.fb.testdatagenerator.TestData_Generator;

public class SignupScenario_DDF extends InitaiteBrowser
{

	@Test(dataProvider = "userdata_su", dataProviderClass=TestData_Generator.class )
	public void tc02_validate_valid_signup_func(String fname, String dob_day, String username) throws Exception
	{
		SignupPage sign = new SignupPage(driver);
		
		sign.click_createnewaccount_bttn();
		sign.enter_first_name(fname);
		sign.select_dob_day(dob_day);
		sign.click_gen_male_radiobttn();
		sign.enter_username_name(username);
	}
	
}
