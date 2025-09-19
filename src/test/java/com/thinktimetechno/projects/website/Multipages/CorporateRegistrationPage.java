package com.thinktimetechno.projects.website.Multipages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.driver.DriverManager;
import com.thinktimetechno.keywords.WebUI;

public class CorporateRegistrationPage {

    public void register01(String fname, String lname, String email, String password, String mobile) {
        String dateTime = new java.text.SimpleDateFormat("yyyyMMddHHmmss").format(new java.util.Date());
        String emailAddress = email.replace("johny", "johny" + dateTime);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_FIRST_NAME), fname);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_LAST_NAME), lname);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_INPUT_EMAIL), emailAddress);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_MOBILE_NO), mobile);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_INPUT_PASSWORD), password);
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_POLICY_BUTTON));
    }

    public void register00(String fname, String lname, String email, String password, String mobile) {
        String dateTime = new java.text.SimpleDateFormat("yyyyMMddHHmmss").format(new java.util.Date());
        String emailAddress = email.replace("johny", "johny" + dateTime);

        WebUI.waitForPageLoaded();
        WebUI.waitForElementClickable(By.xpath(FrameworkConstants.GROUP_FIRST_NAME));
        JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();
        js.executeScript("arguments[0].value='';", WebUI.getWebElement(By.xpath(FrameworkConstants.GROUP_FIRST_NAME)));

        WebUI.setText(By.xpath(FrameworkConstants.GROUP_FIRST_NAME), fname);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_LAST_NAME), lname);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_MOBILE_NO), mobile);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_INPUT_EMAIL), emailAddress);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_INPUT_PASSWORD), password);
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_POLICY_BUTTON));
    }

    public void registergroup(String fname, String lname, String email, String password, String mobile,
            String invitecode) {
        String dateTime = new java.text.SimpleDateFormat("yyyyMMddHHmmss").format(new java.util.Date());
        String emailAddress = email.replace("johndoe", "johndoe" + dateTime);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_FIRST_NAME), fname);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_LAST_NAME), lname);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_MOBILE_NO), mobile);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_INPUT_EMAIL), emailAddress);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_MOBILE_NO), mobile);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_INPUT_PASSWORD), password);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_INVITE_CODE), invitecode);
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_POLICY_BUTTON));
    }

    public void signIn() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_SIGNUP_BTN));
    }

    public void joinFree() throws InterruptedException {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_JOIN_FOR_FREE));
    }

    public void dashboardassertion() {
        WebUI.waitForPageLoaded();
        Assert.assertTrue(WebUI.verifyPageTitleContains("Purchased courses list | Learntastic"));
    }

    public void registerassertion() {
        WebUI.waitForPageLoaded();
        Assert.assertEquals(WebUI.getPageTitle(), "Register | learntastic | online courses");
        if (WebUI.verifyElementExists(By.xpath(FrameworkConstants.GROUP_REG_POPUP))) {
            WebUI.moveToElement(By.xpath(FrameworkConstants.GROUP_REG_POPUP));
            WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_REG_POPUP));
        }
    }

    public void registerassertion1() {
        WebUI.waitForPageLoaded();
        Assert.assertTrue(WebUI.verifyPageTitleContains("Online Safety Training & Continuing Education"));
    }

    public void dashboard01() {
        Assert.assertEquals(WebUI.getPageTitle(), "Dashboard | Learntastic");
    }

    public void loginassertion() {
        WebUI.waitForPageLoaded();
        Assert.assertEquals(WebUI.getPageTitle(), "Student Login | Learntastic");
    }

    public void register02() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_REG02_CLOSE));
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_LOGIN_WITH_GOOGLE));
    }

    public void googleassertion() {
        Assert.assertEquals(WebUI.getPageTitle(), "Sign in - Google Accounts");
    }

    public void gmailInput() {
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_GOOGLE_EMAIL), "shankar@thinktime.in");
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_GOOGLE_NEXT));
    }

    public void gmailPassword() {
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_GOOGLE_PASSWORD), "123456789");
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_GOOGLE_NEXT));
    }

    public void popupclose() {
        WebElement element = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.GROUP_POPUP_CLOSE));
        JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();
        js.executeScript("arguments[0].click();", element);
    }

    public void groupdiscount() {
        WebElement discount = WebUI.getWebElement(By.xpath(FrameworkConstants.GROUP_DISCOUNT));
        JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();
        js.executeScript("arguments[0].click();", discount);
    }

    public void groupdiscountassert() {
        WebUI.waitForPageLoaded();
        Assert.assertTrue(WebUI.verifyPageTitleContains("Group Discount | LearnTastic"));
    }

    public void checkboxselection() {
        WebElement termsCheckbox = WebUI.getWebElement(By.xpath(FrameworkConstants.GROUP_CHECKBOX_SELECTION));
        JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();
        js.executeScript("arguments[0].click();", termsCheckbox);
    }

    public void registerbutton() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_REGISTER_BUTTON));
    }

    public void joinforfree() throws InterruptedException {
        WebUI.waitForElementVisible(By.xpath(FrameworkConstants.GROUP_REG_POPUP));
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_REG_POPUP));
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_JOIN_FOR_FREE_POPUP));
    }

    public void popupassertion() {
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_POPUP_ASSERTION)),
                "Sign up & start learning");
    }

    public void registergroupdetail(String fname, String lname, String companyname, String mobile, String email,
            String password, String industry, String Profession) {
        String dateTime = new java.text.SimpleDateFormat("yyyyMMddHHmmss").format(new java.util.Date());
        String emailid = email.replace("Orgdemo", "Orgdemo" + dateTime);

        WebUI.setText(By.xpath(FrameworkConstants.GROUP_REGISTER_COMPANY), companyname);
        WebUI.setText(By.id(FrameworkConstants.GROUP_REGISTER_EMAIL), emailid);
        WebElement getStartedEle = WebUI.getWebElement(By.xpath(FrameworkConstants.GROUP_REGISTER_GETSTARTED));
        WebUI.scrollToElementToTop(getStartedEle);
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_REGISTER_GETSTARTED));

        WebUI.setText(By.xpath(FrameworkConstants.GROUP_REGISTER_FNAME), fname);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_REGISTER_LNAME), lname);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_REGISTER_MOBILE), mobile);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_REGISTER_PASSWORD), password);
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_REGISTER_NEXT));

        WebUI.selectOptionByText(By.id(FrameworkConstants.GROUP_REGISTER_INDUSTRY), industry);
        WebUI.selectOptionByText(By.id(FrameworkConstants.GROUP_REGISTER_PROFESSION), Profession);
    }
}
