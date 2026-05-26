package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SweetsPage;

public class SweetsTest extends BaseTest {

    @Test
    public void verifyProductsDisplayed() {

        SweetsPage sweetsPage =
                new SweetsPage(driver);

        int productCount =
                sweetsPage.getProductCount();

        Assert.assertTrue(productCount > 0);
    }

    @Test
    public void verifyChocolateCategory() {

        SweetsPage sweetsPage =
                new SweetsPage(driver);

        sweetsPage.clickChocolateCategory();
    }

    @Test
    public void verifyAddToBasketButton() {

        SweetsPage sweetsPage =
                new SweetsPage(driver);

        boolean buttonVisible =
                sweetsPage.isAddToBasketDisplayed();

        Assert.assertTrue(buttonVisible);
    }
}