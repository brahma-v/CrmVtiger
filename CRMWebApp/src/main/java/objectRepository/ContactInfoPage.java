package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactInfoPage {

    @FindBy(className = "dvHeaderText")
    private WebElement headerText;

    public ContactInfoPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public String getContactHeaderText() {
        return headerText.getText();
    }
}
