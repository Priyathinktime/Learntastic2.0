package com.thinktimetechno.projects.website.Multipages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.driver.DriverManager;
import com.thinktimetechno.keywords.WebUI;

public class CorporatePaymentPage {

    public void discountcode() {
        WebUI.waitForPageLoaded();
        WebElement btn = WebUI.waitForElementPresent(By.xpath(FrameworkConstants.BTN_SUBMIT_CART), 15);

        // JavaScript click if normal click fails
        ((JavascriptExecutor) DriverManager.getDriver()).executeScript("arguments[0].click();", btn);
    }

    public void checkoutdetails(String cardnumber, String expirationdate, String securitycode) {
        WebUI.waitForElementPresent(By.xpath(FrameworkConstants.GROUP_CHECKOUT_TITLE));
        Assert.assertEquals(WebUI.getPageTitle(), "Checkout | Learntastic");

        WebUI.switchToFrameByElement(By.xpath(FrameworkConstants.GROUP_IFRAME_SECURE_PAYMENT));
        WebUI.waitForPageLoaded();

        WebUI.setText(By.xpath(FrameworkConstants.GROUP_INPUT_CARD_NUMBER), cardnumber);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_INPUT_EXPIRY), expirationdate);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_INPUT_CVC), securitycode);
    }

    public void country(String country) {
        WebUI.selectOptionByText(By.id(FrameworkConstants.GROUP_SELECT_COUNTRY), country);
    }

    public void paynowbutton() {
        WebUI.switchToDefaultContent();
        By payNow = By.xpath(FrameworkConstants.GROUP_BTN_PAY_NOW);
        WebElement button = WebUI.waitForElementClickable(payNow, 10);

        WebUI.scrollToElementToBottom(button);
        JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();
        js.executeScript("arguments[0].click();", button);
        WebUI.waitForPageLoaded();
    }

    public void successmessage(String expectedTitle) {
        WebUI.waitForPageLoaded();
        WebUI.waitForElementPresent(By.xpath(FrameworkConstants.GROUP_TITLE_THANK_YOU));
        Assert.assertEquals(WebUI.getPageTitle().trim(), expectedTitle);
    }

    public void errorassertion() {
        WebUI.waitForElementPresent(By.xpath(FrameworkConstants.GROUP_MSG_PAYMENT_ERROR));
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_MSG_PAYMENT_ERROR)),
                "Your card’s expiration year is in the past.");
    }

    public void dashboardbutton() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_BTN_DASHBOARD));
    }
}
