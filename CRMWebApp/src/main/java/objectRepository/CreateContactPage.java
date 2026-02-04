package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateContactPage {

    @FindBy(name = "lastname")
    private WebElement lastNameTF;

    @FindBy(name = "support_start_date")
    private WebElement startDateTF;

    @FindBy(xpath = "//input[@title='Save [Alt+S]']")
    private WebElement saveBtn;

    public CreateContactPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void createContact(String lastName, String date) {
        lastNameTF.sendKeys(lastName);
        startDateTF.clear();
        startDateTF.sendKeys(date);
        saveBtn.click();
    }
}
