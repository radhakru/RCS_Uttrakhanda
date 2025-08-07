package RCS_Uttrakhanda_Automation.steps;

 

import org.junit.jupiter.api.Test;

import RCS_Uttrakhanda_Automation.utility.Helper;

public class Society {
	
	@Test
	public void openUrl() {
		Helper.getDriver().get("https://portal-rcs.demoapplication.in/");
	}

}
