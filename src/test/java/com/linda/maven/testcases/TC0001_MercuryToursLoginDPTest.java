package com.linda.maven.testcases;

import org.testng.annotations.Test;

import com.linda.maven.utils.BaseClass;

import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;

public class TC0001_MercuryToursLoginDPTest extends BaseClass{
  @Test(dataProvider = "getLoginData")
  public void invalidLoginTest(String userName, String password) {
	  driver.findElement(By.name("userName")).sendKeys(userName);
	  driver.findElement(By.name("password")).sendKeys(password);
	  WebElement submitBtn = driver.findElement(By.name("submit"));
	  Assert.assertTrue(submitBtn.isDisplayed(), "Submit button is disabled");
	  submitBtn.click();
	  Reporter.log(
			  "Username: "+ userName + " | Password: " + password,
              true
      );
  }
  @BeforeMethod
  public void verifyHomePageTitle() {
	  String actTitle = driver.getTitle();
	  String expTitle = "Welcome: Mercury Tours";
	  Assert.assertEquals(actTitle, expTitle);
	  WebElement signOnLink = driver.findElement(By.linkText("SIGN-ON"));
	  Assert.assertTrue(signOnLink.isDisplayed());
	  signOnLink.click();
  }

  @AfterMethod
  public void goBackToHomePage() {
	  driver.findElement(By.linkText("Home")).click();
  }


  @DataProvider
  public Object[][] getLoginData() {
    return new Object[][] {
      new Object[] { "linda", "testxyz@123" },
      new Object[] { "123456", "abcdwerwr123" },
      new Object[] { "!@#$%^&", "1234etewgdeg" },
      new Object[] { "--------", "@$@#%etewgdeg" },
    };
  }
}
