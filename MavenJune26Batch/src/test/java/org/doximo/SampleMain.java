package org.doximo;

import org.openqa.selenium.WebElement;

public class SampleMain extends BaseClass {

	public static void main(String[] args) {
		launchBrowser();
		maximizeWindow();
		loadUrl("https://www.demoblaze.com/index.html");
		
		LoginPagePOJOClass l=new LoginPagePOJOClass();
		
		btnLogin(l.getLoginIn().get(0));
		
		types(l.getTxtUser().get(0),"yoga123");
		
		types(l.getTxtPass().get(0),"Yoga@123");
		
		btnLogin(l.getBtn().get(0));
		
		quitBrowser();
		

	}

}
