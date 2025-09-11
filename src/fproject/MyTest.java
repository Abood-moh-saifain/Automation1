package fproject;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MyTest {

    private WebDriver driver;
    private final String myWebSite = "https://www.saucedemo.com/";

    @BeforeTest
    public void mySetup() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.get(myWebSite);
    }

    @Test(priority = 1)
    public void loginWithNormalUser() {
        String theUserName = "standard_user";
        String thePassword = "secret_sauce";

        WebElement userNameInput = driver.findElement(By.id("user-name"));
        WebElement passwordInput = driver.findElement(By.id("password"));
        userNameInput.sendKeys(theUserName);
        passwordInput.sendKeys(thePassword);

        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();
    }

    @Test(priority = 2)
	public void AddRandomItem() {
		Random rand = new Random();
		;
		int randomItem = rand.nextInt(6);
		int randomItem2 ; 
		
		if(randomItem==5) {
			 randomItem2 = randomItem-1 ; 

		} else {
			 randomItem2 = randomItem+1 ; 
		}
		
		List <WebElement> AddtoCartButtons = driver.findElements(By.className("btn"));
		
		List<WebElement> ItemsNames = driver.findElements(By.className("inventory_item_name"));
		
		AddtoCartButtons.get(randomItem).click();
		AddtoCartButtons.get(randomItem2).click();

		
		System.out.println(ItemsNames.get(randomItem).getText()+" has been added"+ " and the index for it is "+randomItem);
		
		System.out.println(randomItem);
		System.out.println(randomItem2);
	}

   
}
