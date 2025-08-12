package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SelectedBookPage extends BasePage{

    public SelectedBookPage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//span[@aria-label='Paperback Format:']")
            WebElement paperBack1;
    @FindBy(xpath = "//span[@id='a-autoid-3']")
    WebElement paperBack2;
    @FindBy(xpath = "//input[@id='add-to-cart-button']")
    WebElement addCart;


    public void setPaperBack1(){
        paperBack1.click();
    }
    public void setPaperBack2(){
        paperBack2.click();
    }
    public void selectAddToCart(){
        addCart.click();
    }
}
