package pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LoginPage {
    static WebDriver driver;

    private final By mobileField = By.xpath("//div/div/div/input");
    private final By getCode = By.xpath("//button[contains(text(),'Get verification code')]");
    private final By enterCode = By.xpath("//input[@class='styles_input__0ougC']");
    private final By login = By.xpath("//button[text()='Verify & Continue']");
    private final By account = By.xpath("//div[@class='layout_innerContainer__D48xN']");
    private final By accountCTA = By.xpath("(//p[@class='styles_text__yOTBc'][normalize-space()='Account'])[2]");
    private final By signIn = By.xpath("//a[contains(normalize-space(),'SIGN IN')]");
    private final By signInRegister = By.xpath("//a[contains(normalize-space(),'sign in or register')]");
    private final By countryCode = By.xpath("//div[@class='selected-flag']");


    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void mobileNumber(String mobile) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(1));
        WebElement countryFlag = driver.findElement(By.xpath("//div[@class='selected-flag']"));
        wait.until(ExpectedConditions.elementToBeClickable(countryFlag));
        countryFlag.click();
        driver.findElement(By.xpath("//span[text()='United States']")).click();
        driver.findElement(mobileField).sendKeys(mobile);
    }

    public void getCodeButton(){
        driver.findElement(getCode).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(1));
        wait.until(ExpectedConditions.visibilityOfElementLocated(enterCode));
    }

    public void verificationCode(String code){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(2));
        wait.until(ExpectedConditions.visibilityOfElementLocated(enterCode));
        driver.findElement(enterCode).sendKeys(code);
    }

    public void loginButton(){
        driver.findElement(login).click();
    }

    public boolean verifyAccountLandingPage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(account));
        if(driver.getCurrentUrl().contains("/account")){
            return true;
        } else {
            return false;
        }
    }

    public void injectCaptchaToken(String token) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Reveal and inject token
        js.executeScript("document.getElementById('g-recaptcha-response').style.display='block';");
        js.executeScript("document.getElementById('g-recaptcha-response').value='" + token + "';");

        // Optional: add hidden input manually if reCAPTCHA element is missing
        js.executeScript("if(!document.getElementById('g-recaptcha-response')) {" +
                "var input = document.createElement('textarea');" +
                "input.id = 'g-recaptcha-response';" +
                "input.name = 'g-recaptcha-response';" +
                "input.style='display:block';" +
                "input.value = '" + token + "';" +
                "document.body.appendChild(input);" +
                "}");
    }

    public void clickAccountCTA(){
        driver.findElement(accountCTA).click();
    }

    public void clickSignIn(){
        driver.findElement(signIn).click();
    }

    public void clickRegisterOrSignIn(){
//        WebElement register = driver.findElement(signInRegister);
//        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
//        wait.until(ExpectedConditions.elementToBeClickable(register));
//        register.click();
        driver.findElement(signInRegister).click();
    }

//   public void getOTPMsg()   {
//            UiAutomator2Options options = new UiAutomator2Options();
//            options.setDeviceName("Android Emulator"); // Change as per your setup
//            options.setPlatformName("Android");
//            options.setAppPackage("com.google.android.apps.messaging"); // Default messaging app
//            options.setAppActivity("com.google.android.apps.messaging.ui.ConversationListActivity");
//
//            driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), options);
//            driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
//
//            String otp = getOTP();
//            System.out.println("Extracted OTP: " + otp);
//
//            driver.quit();
//    }
//
//        public static String getOTP() {
//            // Open the latest message
//            List allMessages = driver.findElements(By.id("com.google.android.apps.messaging:id/conversation_snippet"));
//            if (!allMessages.isEmpty()) {
//                allMessages.get(0).click();
//            }
//
//            // Get latest message text
//            String messageBody = driver.findElement(By.id("com.google.android.apps.messaging:id/message_text")).getText();
//            System.out.println("Full Message: " + messageBody);
//
//            // Extract OTP using regex
//            Pattern otpPattern = Pattern.compile("\\b\\d{4,6}\\b");
//            Matcher matcher = otpPattern.matcher(messageBody);
//
//            if (matcher.find()) {
//                return matcher.group(0);
//            } else {
//                return "OTP not found in message.";
//            }
//        }

    public void countryCode() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOfElementLocated(countryCode));
        driver.findElement(countryCode).click();
        driver.findElement(By.xpath("//li[@data-flag-key='flag_no_201']")).click();
    }

    public String validateLoginPage() {
        return driver.getCurrentUrl();
    }



}
