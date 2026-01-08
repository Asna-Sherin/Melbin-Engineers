package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	WebDriver driver;
	WebDriverWait wait;
	public HomePage(WebDriver driver) {
		this.driver=driver;
	}
	By prevarrow=By.xpath("/html/body/div[4]/button[1]");
	By slides=By.cssSelector(".slide");
	By phn1=By.xpath("/html/body/div[2]/div/div[2]/div[1]/div[2]/a[1]");
	By phn2=By.xpath("/html/body/div[2]/div/div[2]/div[1]/div[2]/a[2]");
	By mail1=By.xpath("/html/body/div[2]/div/div[2]/div[2]/div[2]/a[1]");
	By mail2=By.xpath("/html/body/div[2]/div/div[2]/div[2]/div[2]/a[2]");
	public void gettitle1() {
		System.out.println(driver.getTitle());
	}
	public void clickprevbutton() {
		driver.findElement(prevarrow).click();
	}
	public int slidescount() {
		System.out.println(driver.findElements(slides).size());
		return driver.findElements(slides).size();
	}
	public String getphn1href() {
		WebElement phn=driver.findElement(phn1);
		return phn.getAttribute("href");
	}
	public void clickphnlink() {
		driver.findElement(phn1).click();
	}
	public String getphn2href() {
		WebElement phn=driver.findElement(phn2);
		return phn.getAttribute("href");
	}
	public void clickphn2ink() {
		driver.findElement(phn2).click();
	}
	public String getmail1href() {
		WebElement mail=driver.findElement(mail1);
		return mail.getAttribute("href");
	}
	public void clickmail1link() {
		driver.findElement(mail1).click();
	}
	public String getmail2href() {
		WebElement mail=driver.findElement(mail2);
		return mail.getAttribute("href");
	}
	public void clickmail2link() {
		driver.findElement(mail2).click();
	}
	
}
