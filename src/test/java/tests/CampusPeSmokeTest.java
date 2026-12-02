package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.net.URI;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** Read-only smoke and negative tests for the CampusPe pre-production UI. */
class CampusPeSmokeTest {
    private static final String BASE_URL = System.getProperty(
            "campuspe.baseUrl", "https://preprod-5927.campuspe.com/");
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void startBrowser() throws Exception {
        String remoteUrl = System.getProperty("webdriver.remote.url");
        driver = remoteUrl == null || remoteUrl.isBlank()
                ? new ChromeDriver() // Selenium Manager resolves a local driver.
                : new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) driver.quit();
    }

    @Test
    void homePageLoads() {
        driver.get(BASE_URL);
        wait.until(d -> !d.getTitle().isBlank());
        assertTrue(driver.getCurrentUrl().startsWith(BASE_URL));
        assertTrue(driver.findElement(By.tagName("body")).isDisplayed());
        saveScreenshot("AUTOMATED_TC_HOME_001_Homepage.png");
    }

    @Test
    void signInFormIsReachableAndShowsBothFields() {
        openSignIn();
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[placeholder='you@example.com']"))).isDisplayed());
        assertTrue(driver.findElement(By.cssSelector(
                "input[placeholder='Enter your password']")).isDisplayed());
        saveScreenshot("AUTOMATED_TC_LOGIN_001_SignInForm.png");
    }

    @Test
    void blankCredentialsKeepSignInDisabled() {
        openSignIn();
        WebElement email = driver.findElement(By.cssSelector("input[placeholder='you@example.com']"));
        WebElement password = driver.findElement(By.cssSelector("input[placeholder='Enter your password']"));
        assertTrue(email.getAttribute("value").isEmpty(), "Email should start empty.");
        assertTrue(password.getAttribute("value").isEmpty(), "Password should start empty.");
        assertFalse(formSignInButton().isEnabled(), "Sign In should remain disabled for empty fields.");
        saveScreenshot("AUTOMATED_TC_LOGIN_003_Empty_Credentials.png");
    }

    @Test
    void malformedEmailIsRejectedByBrowserValidation() {
        openSignIn();
        WebElement email = driver.findElement(By.cssSelector("input[placeholder='you@example.com']"));
        email.sendKeys("qa-invalid-email");
        driver.findElement(By.cssSelector("input[placeholder='Enter your password']")).sendKeys("SyntheticPass123!");
        assertTrue((Boolean) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].validity.typeMismatch;", email),
                "Malformed email should fail native email input validation.");
        saveScreenshot("AUTOMATED_TC_LOGIN_005_Invalid_Email.png");
    }

    @Test
    void syntheticUnknownUserIsRejected() {
        openSignIn();
        driver.findElement(By.cssSelector("input[placeholder='you@example.com']"))
                .sendKeys("campuspe.qa.unknown.20261202@example.invalid");
        driver.findElement(By.cssSelector("input[placeholder='Enter your password']"))
                .sendKeys("SyntheticInvalidPass123!");
        clickFormSignIn();
        WebElement body = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
        wait.until(d -> body.getText().contains("incorrect") || body.getText().contains("invalid")
                || body.getText().contains("required"));
        String content = body.getText().toLowerCase();
        assertTrue(content.contains("incorrect") || content.contains("invalid") || content.contains("required"));
        saveScreenshot("AUTOMATED_TC_LOGIN_002_Invalid_Credentials.png");
    }

    @Test
    void signUpEntryPointIsAvailable() {
        driver.get(BASE_URL);
        WebElement signUp = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Sign Up'] | //a[normalize-space()='Sign Up']")));
        assertTrue(signUp.isDisplayed());
        saveScreenshot("AUTOMATED_TC_SIGNUP_001_Entry.png");
    }

    private void openSignIn() {
        driver.get(BASE_URL);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
                "//button[normalize-space()='Sign In'] | //a[normalize-space()='Sign In']"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[placeholder='you@example.com']")));
    }

    private void clickFormSignIn() {
        WebElement button = formSignInButton();
        assertTrue(button.isEnabled(), "Sign In should be enabled when credentials are present.");
        button.click();
    }

    private WebElement formSignInButton() {
        List<WebElement> buttons = driver.findElements(
                By.xpath("//button[normalize-space()='Sign In']"));
        assertFalse(buttons.isEmpty(), "Sign In button should be present.");
        return buttons.get(buttons.size() - 1);
    }

    private void saveScreenshot(String name) {
        try {
            Path folder = Path.of("submission", "evidence");
            Files.createDirectories(folder);
            Files.copy(((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath(),
                    folder.resolve(name), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new IllegalStateException("Could not save evidence screenshot", e);
        }
    }
}
