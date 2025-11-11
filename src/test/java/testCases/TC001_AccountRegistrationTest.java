package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

public class TC001_AccountRegistrationTest extends BaseTest {



    @Test(groups= {"Regression","Master"})
    public void test_account_Registration() {

        logger.info("********Starting TC001_AccountRegistrationTest*********");

        try {
           // driver.get(conpro.getProperty("url"));
            //test steps
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            logger.info("Clicked on My Account link");
            hp.clickRegister();
            logger.info("Clicked on Register link");

            AccountRegistrationPage regpage = new AccountRegistrationPage(driver);

            logger.info("Providing customer data");
            regpage.setFirstName(genRandomString());
            regpage.setLastName(genRandomString());
            regpage.setEmail(genRandomString() + "@gmail.com");
            regpage.setTelephone(genRandomNumber());
            String password = genRandomAlphaNumeric();
            regpage.setPassword(password);
            regpage.setConfirmPassword(password);
            regpage.acceptPrivacyPolicy();
            regpage.clickContinue();

            logger.info("validating expected message");

            String confmsg = regpage.getConfirmationMsg();
            if(confmsg.equals("Your Account Has Been Created!")) {
                Assert.assertTrue(true);
                //logger.info("Account Registration Success");
            } else {
                logger.error("Test case failed");
                logger.debug("Debug logs");
                Assert.assertTrue(false);
            }

           // Assert.assertEquals(confmsg, "Your Account Has Been Created!!!");
        }
        catch (Exception e) {

            Assert.fail();
        }
        logger.info("********Finished TC001_AccountRegistrationTest*********");


    }
}
