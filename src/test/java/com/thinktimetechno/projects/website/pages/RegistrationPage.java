package com.thinktimetechno.projects.website.pages;

import java.time.Duration;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.thinktimetechno.driver.DriverManager;
import com.thinktimetechno.keywords.WebUI;
import com.thinktimetechno.constants.FrameworkConstants;

public class RegistrationPage {

    // mapped By objects created from FrameworkConstants
    private By inputEmail = By.xpath(FrameworkConstants.REG_INPUT_EMAIL);
    private By inputPassword = By.xpath(FrameworkConstants.REG_INPUT_PASSWORD);
    private By policyButton = By.xpath(FrameworkConstants.REG_POLICY_BUTTON_NAME); // used where name was used
    private By policyButtonById = By.xpath(FrameworkConstants.REG_POLICY_BUTTON_ID); // used where id is referenced
    private By mobileno = By.xpath(FrameworkConstants.REG_MOBILE_NO_NAME);
    private By firstname = By.xpath(FrameworkConstants.REG_FIRST_NAME_BY_NAME); // name-based
    private By firstnameById = By.xpath(FrameworkConstants.REG_FIRST_NAME_BY_ID); // id-based
    private By lastname = By.xpath(FrameworkConstants.REG_LAST_NAME);

    private By inviteCode = By.xpath(FrameworkConstants.REG_INVITE_CODE);
    private By signupButtonNormalize = By.xpath(FrameworkConstants.REG_SIGNUP_BUTTON_NORMALIZE);
    private By joinForFreeButton = By.xpath(FrameworkConstants.REG_JOIN_FOR_FREE_BUTTON_DOT);
    private By modalCloseButton = By.xpath(FrameworkConstants.REG_MODAL_CLOSE_BUTTON);
    private By closeModalButton = By.xpath(FrameworkConstants.REG_BUTTON_CLOSE_MODAL);
    private By loginWithGoogleSpan = By.xpath(FrameworkConstants.REG_LOGIN_WITH_GOOGLE_SPAN);
    private By gmailIdentifier = By.xpath(FrameworkConstants.REG_GMAIL_IDENTIFIER);
    private By gmailPasswd = By.xpath(FrameworkConstants.REG_GMAIL_PASSWD);
    private By nextSpan = By.xpath(FrameworkConstants.REG_NEXT_SPAN);
    private By joinforFreeHomeDescButton = By.xpath(FrameworkConstants.REG_JOINFORFREE_HOMEDESC_BUTTON);
    private By signupStartLearningP = By.xpath(FrameworkConstants.REG_SIGNUP_START_LEARNING_P);
    private By companyName = By.xpath(FrameworkConstants.REG_COMPANY_NAME);
    private By firstEmailIndex1 = By.xpath(FrameworkConstants.REG_FIRST_EMAIL_INDEX1);
    private By groupDiscountLink = By.xpath(FrameworkConstants.REG_GROUP_DISCOUNT_LINK);

    public void register01(String fname, String lname, String email, String password, String mobile) {
        String dateTime = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        String emailAddress = email.replace("johny", "johny" + dateTime);
        WebUI.waitForPageLoaded();
        WebUI.setText(firstname, fname);
        WebUI.setText(lastname, lname);
        WebUI.setText(inputEmail, emailAddress);
        WebUI.setText(mobileno, mobile);
        WebUI.setText(inputPassword, password);
        WebUI.clickElement(policyButton);
    }

    public void register00(String fname, String lname, String email, String password, String mobile) {

        String dateTime = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        String emailAddress = email.replace("johny", "johny" + dateTime);

        WebUI.waitForPageLoaded();
        WebUI.waitForElementClickable(firstnameById);
        JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();
        js.executeScript("arguments[0].value='';", WebUI.getWebElement(firstname));

        WebUI.setText(firstnameById, fname);
        WebUI.setText(lastname, lname);
        WebUI.setText(mobileno, mobile);
        WebUI.setText(inputEmail, emailAddress);
        WebUI.setText(inputPassword, password);
        WebUI.clickElement(policyButton);
    }

    public void registergroup(String fname, String lname, String email, String password, String mobile,
            String invitecode) {
        String dateTime = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        String emailAddress = email.replace("johndoe", "johndoe" + dateTime);
        WebUI.waitForPageLoaded();
        WebUI.setText(firstname, fname);
        WebUI.setText(lastname, lname);
        WebUI.setText(mobileno, mobile);
        WebUI.setText(inputEmail, emailAddress);
        WebUI.setText(mobileno, mobile);
        WebUI.setText(inputPassword, password);
        WebUI.setText(inviteCode, invitecode);
        WebUI.clickElement(policyButton);
    }

    public void signIn() {
        WebUI.clickElement(signupButtonNormalize);
    }

    public void joinFree() throws InterruptedException {
        WebUI.clickElement(joinForFreeButton);
    }

    public void dashboardassertion() {
        Assert.assertTrue(WebUI.verifyPageTitleContains("Purchased courses list | Learntastic"));
    }

    public void dashboardassertion01() {
        WebUI.waitForPageLoaded();
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(30));
        wait.until(ExpectedConditions.titleContains("Purchased courses list | Learntastic"));
        Assert.assertEquals(WebUI.getPageTitle(), "Purchased courses list | Learntastic");
    }

    public void registerassertion() {
        WebUI.waitForPageLoaded();
        Assert.assertEquals(WebUI.getPageTitle(), "Register | learntastic | online courses");
        if (WebUI.verifyElementExists(modalCloseButton)) {
            WebUI.moveToElement(modalCloseButton);
            WebUI.clickElementWithJs(modalCloseButton);
        }
    }

    public void registerassertion1() {
        WebUI.waitForPageLoaded();
        Assert.assertEquals(WebUI.getPageTitle(), "Purchased courses list | Learntastic");
    }

    public void loginassertion() {
        WebUI.waitForPageLoaded();
        Assert.assertEquals(WebUI.getPageTitle(), "Student Login | Learntastic");
    }

    public void register02() {
        WebUI.clickElement(closeModalButton);
        WebUI.clickElement(loginWithGoogleSpan);
    }

    public void googleassertion() {
        Assert.assertEquals(WebUI.getPageTitle(), "Sign in - Google Accounts");
    }

    public void gmailInput() {
        WebUI.setText(gmailIdentifier, "shankar@thinktime.in");
        WebUI.clickElement(nextSpan);
    }

    public void gmailPassword() {
        WebUI.setText(gmailPasswd, "123456789");
        WebUI.clickElement(nextSpan);
    }

    public void popupclose() {
        WebUI.waitForElementVisible(modalCloseButton, 10);
        WebUI.waitForElementClickable(modalCloseButton, 10);
        WebUI.clickElement(modalCloseButton);
    }

    public void joinforfree() throws InterruptedException {
        if (WebUI.verifyElementExists(modalCloseButton)) {
            WebUI.moveToElement(modalCloseButton);
            WebUI.clickElementWithJs(modalCloseButton);
        }
        WebUI.clickElementWithJs(joinforFreeHomeDescButton);
    }

    public void popupassertion() {
        Assert.assertEquals(WebUI.getTextElement(signupStartLearningP), "Sign up & start learning");
    }

    public void registergroupdetail(String fname, String lname, String companyname, String mobile, String email,
            String password) {
        String dateTime = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        String emailid = email.replace("Orgdemo", "Orgdemo" + dateTime);

        WebUI.setText(firstnameById, fname);
        WebUI.setText(lastname, lname);
        WebUI.setText(companyName, companyname);
        WebUI.setText(mobileno, mobile);
        WebUI.setText(firstEmailIndex1, emailid);
        WebUI.setText(inputPassword, password);
    }

    public void registerbutton() {
        WebUI.clickElement(signupButtonNormalize);
    }

    public void checkbox() {
        WebElement termsCheckbox = WebUI.getWebElement(policyButtonById);
        JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();
        js.executeScript("arguments[0].click();", termsCheckbox);
    }

    public void groupdiscount() {
        WebElement discount = WebUI.getWebElement(groupDiscountLink);
        JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();
        js.executeScript("arguments[0].click();", discount);
    }

    public void loginassertion01() {
        Assert.assertEquals(WebUI.getPageTitle(), "Login");
    }
}
