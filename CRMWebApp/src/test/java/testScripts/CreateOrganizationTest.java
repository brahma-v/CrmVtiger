package testScripts;

import org.testng.Assert;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepository.CreateOrganizationPage;
import objectRepository.HomePage;
import objectRepository.OrganizationInfoPage;
import objectRepository.OrganizationsPage;

public class CreateOrganizationTest extends BaseClass {

    @Test(groups = "smoke")
    public void createOrganizationTest() {
    }

    public void createOrganizationWithIndustryTest() {

        HomePage hp = new HomePage(driver);
        hp.clickOrganizationLink();

        OrganizationsPage op = new OrganizationsPage(driver);
        op.clickCreateOrgImg();

        CreateOrganizationPage cop = new CreateOrganizationPage(driver);
        String orgName = "Org_" + System.currentTimeMillis();
        cop.createOrganization(orgName, "Healthcare");

        OrganizationInfoPage oip = new OrganizationInfoPage(driver);
        Assert.assertTrue(oip.getOrgHeaderText().contains(orgName));
    }
}
