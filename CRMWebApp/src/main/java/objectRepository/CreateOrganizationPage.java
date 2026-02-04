package objectRepository;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreateOrganizationPage {

    @FindBy(name = "accountname")
    private WebElement orgNameTF;

    @FindBy(name = "industry")
    private WebElement industryDD;

    @FindBy(xpath = "//input[@title='Save [Alt+S]']")
    private WebElement saveBtn;

    public CreateOrganizationPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void createOrganization(String orgName, String industry) {
        orgNameTF.sendKeys(orgName);
        new Select(industryDD).selectByVisibleText(industry);
        saveBtn.click();
    }
}

