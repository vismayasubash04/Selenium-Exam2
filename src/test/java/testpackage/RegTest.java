package testpackage;

import org.testng.annotations.Test;

import basepackage.BaseClass;

public class RegTest extends BaseClass {
	@Test(priority=1)
	public void regtest_mthd() {
		regobj.reg_mthd("vismaya", "subash", "vis@gmail.com");
		regobj.gender_mthd();
		regobj.mobile_mthd("8590267694");
		
		regobj.subject_mthd("english");
		regobj.hobby_mthd();
		regobj.city_mthd("NCR");
		regobj.screenshot_mthd();
	}

}
