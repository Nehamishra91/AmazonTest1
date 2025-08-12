package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ShoppingCartPage extends BasePage {

    public ShoppingCartPage(WebDriver driver) {
        super(driver);
    }


    @FindBy(xpath = "//span[@aria-hidden='true']")
    WebElement bookPresentInCart;

    @FindBy(xpath = "//h1[@class='a-size-medium-plus a-color-base sw-atc-text a-text-bold']")
    WebElement bookPresentInCart2;

    @FindBy(xpath = "//input[@id='twotabsearchtextbox']")
    WebElement cartPageSearchOption;

    @FindBy(xpath = "//input[@id='nav-search-submit-button']")
    WebElement selectOption;

    public boolean isBookPresentInCart() {

        boolean present = bookPresentInCart.isDisplayed();
        return present;
    }
    public boolean isBookPresentInCart2() {

        boolean present = bookPresentInCart2.isDisplayed();
        return present;
    }

    public void searchInCartPage(String product2){
       cartPageSearchOption.sendKeys(product2);
    }

    public void setSelectOption(){
        selectOption.click();
    }
}



