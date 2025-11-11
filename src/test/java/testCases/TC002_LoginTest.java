package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class TC002_LoginTest  extends BaseTest {

    @Test(groups={"Sanity","Master"})
    public void verify_login()
    {
        logger.info("***** Starting TC002_LoginTest *****");
        try {
            //HomePage
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            hp.clickLogin();
            logger.info("Clicked on My Account and Login");

            //LoginPage
            LoginPage lp = new LoginPage(driver);
            lp.setEmail(conpro.getProperty("email"));
            lp.setPassword(conpro.getProperty("password"));
            lp.clickLogin();
            logger.info("Provided login details");

            //MyAccountPage
            MyAccountPage macc = new MyAccountPage(driver);
            boolean targetpage = macc.isMyAccountPageExists();
            Assert.assertEquals(targetpage, true, "Login Unsuccessful");
        }
        catch (Exception e)
        {
            Assert.fail();
        }
        logger.info("***** Finished TC002_LoginTest *****");
    }

}
