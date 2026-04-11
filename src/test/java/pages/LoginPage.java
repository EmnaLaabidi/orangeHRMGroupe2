package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
WebDriverWait wait; // Ce variable permet de gérer l'attente sur la page web
private WebDriver driver;
public LoginPage(WebDriver driver) {
    this.driver = driver;
    wait = new WebDriverWait(driver, Duration.ofSeconds(10));
}
private final By NomUtilisateur = By.name("username");
private final By MotDePasse = By.name("password");
private final By BouttonDeLogin = By.xpath("//button[@type='submit']");
private final By dashboardTitle = By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[1]/span/h6");
private final By userProfile = By.className("Richard Dan");
private final By errorMessage = By.xpath("//p[contains(text(),'Invalid')]");

public boolean isUserNameDisplayed() { //cette fonction permet de vérifier l'affichage du champ username
	return wait.until(ExpectedConditions.visibilityOfElementLocated(NomUtilisateur)).isDisplayed();
//Boolean veut dire vrai ou faux : s'affiche ou ne s'affiche pas	

}
public boolean isPassWordDisplayed() {
	return wait.until(ExpectedConditions.visibilityOfElementLocated(MotDePasse)).isDisplayed();//cette fonction permet de vérifier l'affichage du champ password
	
	
	}

public boolean isLoginDisplayed() {
	return wait.until(ExpectedConditions.visibilityOfElementLocated(BouttonDeLogin)).isDisplayed();
}

public boolean isLoginEnabled() {
	return wait.until(ExpectedConditions.visibilityOfElementLocated(BouttonDeLogin)).isEnabled(); //cette fonction permet de vérifier si le boutton est actif ou pas
}

public void EntrerNomUtilisateur(String UsernameValue) {
	wait.until(ExpectedConditions.visibilityOfElementLocated(NomUtilisateur)).sendKeys(UsernameValue); // Vérifie que le champ username est visible à l’écran
}

public void EntrerMotDePasse(String PasswordValue) {
	wait.until(ExpectedConditions.visibilityOfElementLocated(MotDePasse)).sendKeys(PasswordValue); // Vérifie que le champ Password est visible à l’écran
}

public void ClikSurLogin() {
	wait.until(ExpectedConditions.visibilityOfElementLocated(BouttonDeLogin)).click();// Vérifie que le champ Login est visible à l’écran
}
public boolean isDashboardDisplayed() {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardTitle)).isDisplayed();// Vérifie que tu es arrivé sur la page Dashboard
}

public boolean isUserProfileDisplayed() {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(userProfile)).isDisplayed(); //Vérifie que l’utilisateur est connecté (nom affiché en haut)
}

public boolean isErrorDisplayed() {
    return !driver.findElements(errorMessage).isEmpty(); //Vérifie s’il y a un message d’erreur
}
}
