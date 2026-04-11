package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;

public class TC001_TesterLaConnexionAvecdesInformationsValides {
	

    @Test
    public void testLoginValide() {

        WebDriver driver = null;
		LoginPage loginPage = new LoginPage(driver);

        Assert.assertTrue(loginPage.isUserNameDisplayed());
        Assert.assertTrue(loginPage.isPassWordDisplayed());
        Assert.assertTrue(loginPage.isLoginDisplayed());

        loginPage.EntrerNomUtilisateur("Admin");
        loginPage.EntrerMotDePasse("admin123");
        loginPage.ClikSurLogin();
    }
}

