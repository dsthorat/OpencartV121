package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import utilities.DataProviders;

public class TC003_LoginDDT  extends BaseTest {

   @Test(dataProvider="LoginData",dataProviderClass = DataProviders.class,groups = "DataDriven")
    public void verify_LoginDDT(String email, String password, String exp) {

       logger.info("*******Starting TC003_LoginDDT*******");

       try {
           //HomePage
           HomePage hp = new HomePage(driver);
           hp.clickMyAccount();
           hp.clickLogin();
           logger.info("Clicked on My Account and Login");

           //LoginPage
           LoginPage lp = new LoginPage(driver);
           /*lp.setEmail(email);
           lp.setPassword(password);*/
           lp.setEmail(conpro.getProperty("email"));
           lp.setPassword(conpro.getProperty("password"));
           lp.clickLogin();
           logger.info("Provided login details");

           //MyAccountPage
           MyAccountPage macc = new MyAccountPage(driver);
           boolean targetpage = macc.isMyAccountPageExists();

        /* Data is valid-- login sucess--test pass -logout
                           login fail-- test fail
           Data is invalid-- login sucess-- test fail-- logout
                             login fail-- test pass
         */

           if (exp.equalsIgnoreCase("Valid")) { //  data is valid
               if (targetpage) { //login success

                   macc.clickLogout();
                   Assert.assertTrue(true); // test pass
                   logger.info("Login test passed");
               } else {
                   Assert.assertTrue(false);
                   logger.error("Login test failed");
               }
           }
           if (exp.equalsIgnoreCase("Invalid")) { // data is invalid
               if (targetpage) { // login success
                   macc.clickLogout();
                   Assert.assertTrue(false); // test fail
                   logger.error("Login test failed");
               } else {
                   Assert.assertTrue(true); // test pass
                   logger.info("Login test passed");
               }
           }
       }
            catch(Exception e)
            {
                Assert.fail();
            }
                logger.info("*******Finished TC003_LoginDDT*******");
            }

    }


