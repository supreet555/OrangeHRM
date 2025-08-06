package com.orangehrm.testscript;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.orangehrm.generic.BaseClass;

@Listeners(com.orangehrm.generic.ListenerImplementation.class)
public class TestModule extends BaseClass {
	@Test
	public void createTest() {
		Reporter.log("createTest", true);
	}
	
	@Test
	public void modifyTest() {
		Assert.fail();
		Reporter.log("modifyTest", true);
	}
}
