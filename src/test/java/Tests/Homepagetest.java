package Tests;

import org.testng.annotations.Test;

import Base.BaseClass;
import Pages.HomePage;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Homepagetest extends BaseClass {
	  HomePage home;
@BeforeMethod
public void Homepage() {
	home=new HomePage(driver);
}
  @Test(priority=1)
  public void tsettitle() {
	  home.gettitle1();
  }
 @Test(priority=2)
 public void clickprevbuttn() {
	 home.clickprevbutton();
 }
@Test(priority=3)
public void slidecount() {
	home.slidescount();
}
@Test(priority=4)
public void clickphn1() {
	String href=home.getphn1href();
	Assert.assertTrue(href.startsWith("tel"),"ph num iis not configured with tel");
	System.out.println("phn num is validated:"+href);
	home.clickphnlink();
}
@Test(priority=5)
public void clickphn2() {
	String href=home.getphn2href();
	Assert.assertTrue(href.startsWith("tel"),"ph num iis not configured with tel");
	System.out.println("phn num is validated:"+href);
	home.clickphn2ink();
}
@Test(priority=5)
public void clickmail1() {
	String href=home.getmail1href();
	Assert.assertTrue(href.startsWith("mailto"),"mail is not configured with mailto");
	System.out.println("phn num is validated:"+href);
	home.clickmail2link();
}
@Test(priority=5)
public void clickmail2() {
	String href=home.getmail2href();
	Assert.assertTrue(href.startsWith("mailto"),"mail is not configured with mailto");
	System.out.println("phn num is validated:"+href);
	home.clickmail2link();
}
  @AfterMethod
  public void afterMethod() {
  }

}
