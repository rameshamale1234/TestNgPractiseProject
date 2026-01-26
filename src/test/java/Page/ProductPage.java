package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
	
    private WebDriver driver;

    public ProductPage(WebDriver driver) {
		this.driver = driver;
	}
    
    By searchBox = By.id("search_product");
    
    public void enterProductInSearchBox(String productName) {
		driver.findElement(searchBox).clear();
		driver.findElement(searchBox).sendKeys(productName);
	}
    
}
