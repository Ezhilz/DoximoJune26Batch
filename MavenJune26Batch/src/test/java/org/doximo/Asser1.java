package org.doximo;

import org.junit.Assert;
import org.testng.annotations.Test;

public class Asser1 {
	@Test(groups="reg")
	private void tc1() {		
		Assert.assertTrue(false);
		System.out.println("Test Case 1");
		
	}
	
	@Test(dependsOnGroups= "reg",alwaysRun=true)
	private void tc2() {
		System.out.println("Test Case 2");
		
	}
	
	@Test(groups="reg")
	private void tc3() {
		System.out.println("Test Case 3");
	}
}
