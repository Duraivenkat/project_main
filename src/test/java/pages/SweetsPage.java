package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class SweetsPage extends BasePage {

    WebDriver driver;

    public SweetsPage(WebDriver driver) {

        super(driver);

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[contains(@class,'card')]")
    List<WebElement> sweetProducts;

    @FindBy(xpath = "//h4[contains(text(),'Chocolate')]/ancestor::div[contains(@class,'card')]//a[contains(@class,'addItem')]")
    WebElement chocolateCategory;

    @FindBy(xpath = "//a[contains(text(),'Add to Basket')]")
    WebElement addToBasketButton;

    @FindBy(xpath = "//h3")
    WebElement productName;

    public int getProductCount() {

        waitForElement(sweetProducts.get(0));

        return sweetProducts.size();
    }

    public void clickChocolateCategory() {

        waitForElement(chocolateCategory);

        chocolateCategory.click();
    }

    public boolean isAddToBasketDisplayed() {

        waitForElement(addToBasketButton);

        return addToBasketButton.isDisplayed();
    }

    public String getProductName() {

        waitForElement(productName);

        return productName.getText();
    }
}