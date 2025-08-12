package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchBookPage extends BasePage
{
    String book;
    public SearchBookPage(WebDriver driver){
super(driver);
    }

    @FindBy(xpath = "//h2[contains(@aria-label, 'The Psychology of Money')]")
    WebElement bookName1;

    @FindBy(xpath = "//h2[contains(@aria-label, 'Metamorphosis')]")
    WebElement bookName2;

    public boolean book1IsPresent(){
       book=bookName1.getText();
        boolean present= book.equalsIgnoreCase("The Psychology of Money");
        //System.out.println(book);
        //System.out.println(present);
        return present;
    }
    public boolean book2IsPresent(){
        book=bookName2.getText();
        boolean present= book.equalsIgnoreCase("Metamorphosis");
        //System.out.println(book);
        //System.out.println(present);
        return present;
    }

    public void selectBookPage1(){
        bookName1.click();
    }
    public void selectBookPage2(){
        bookName2.click();
    }


}
