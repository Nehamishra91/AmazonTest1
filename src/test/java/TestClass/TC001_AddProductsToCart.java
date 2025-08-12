package TestClass;

import PageObject.HomePage;
import PageObject.SearchBookPage;

import PageObject.SelectedBookPage;
import PageObject.ShoppingCartPage;
import TestBase.BaseTest;
import org.junit.Assert;

import org.testng.annotations.Test;


public class TC001_AddProductsToCart extends BaseTest {
    @Test(priority = 0)
    public void verifyProduct1InCart() {
        logger.info("***Starting to add First Product***");
        try {
            HomePage hp = new HomePage(driver);
            hp.enterProduct(p.getProperty("product1"));
            hp.hitSearch();
            SearchBookPage sp = new SearchBookPage(driver);
            sp.selectBookPage1();
            SelectedBookPage sbp = new SelectedBookPage(driver);
            sbp.setPaperBack1();
            sbp.selectAddToCart();
            ShoppingCartPage scp = new ShoppingCartPage(driver);
            scp.isBookPresentInCart();
            logger.info("******First Product Added******");
            Assert.assertTrue(scp.isBookPresentInCart());
        } catch (Exception e) {
            logger.info("Test Case Failed");
            Assert.fail();
        }
    }

    @Test(priority = 1)
    public void verifyProduct2InCart() {
        logger.info("***Starting to add Second Product***");
        try {
            ShoppingCartPage scp = new ShoppingCartPage(driver);
            scp.searchInCartPage(p.getProperty("product2"));
            scp.setSelectOption();
            SearchBookPage sp = new SearchBookPage(driver);
            sp.selectBookPage2();
            SelectedBookPage sbp = new SelectedBookPage(driver);
            sbp.setPaperBack2();
            sbp.selectAddToCart();
            scp.isBookPresentInCart2();
            logger.info("******Second Product Added******");

            Assert.assertTrue(scp.isBookPresentInCart());

        } catch (Exception e) {
            logger.info("Test Case Failed");
            Assert.fail();
        }
    }
}
