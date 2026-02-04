package testScripts;

import org.testng.Assert;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepository.ContactInfoPage;
import objectRepository.ContactsPage;
import objectRepository.CreateContactPage;
import objectRepository.HomePage;

public class CreateContactTest extends BaseClass {

    @Test(groups="regression")
    public void createContactWithDateTest() {

        HomePage hp = new HomePage(driver);
        hp.clickContactsLink();

        ContactsPage cp = new ContactsPage(driver);
        cp.clickCreateContact();

        CreateContactPage ccp = new CreateContactPage(driver);
        String lastName = "User_" + System.currentTimeMillis();
        ccp.createContact(lastName, "2026-02-04");

        ContactInfoPage cip = new ContactInfoPage(driver);
        Assert.assertTrue(cip.getContactHeaderText().contains(lastName));
    }
}
