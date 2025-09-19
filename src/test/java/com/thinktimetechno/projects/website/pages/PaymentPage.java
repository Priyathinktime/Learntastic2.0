package com.thinktimetechno.projects.website.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.driver.DriverManager;
import com.thinktimetechno.keywords.WebUI;

public class PaymentPage {

    public void discount() {
        By proceedToCheckoutButton = By.xpath(FrameworkConstants.PAY_BTN_SUBMIT_CART);
        WebUI.waitForElementPresent(proceedToCheckoutButton);
        WebElement btn = WebUI.getWebElement(proceedToCheckoutButton);

        // JavaScript click if normal click fails
        ((JavascriptExecutor) DriverManager.getDriver()).executeScript("arguments[0].click();", btn);
    }

    public void carddetails(String cardnumber, String expirationdate, String securitycode) {
        WebUI.waitForElementPresent(By.xpath(FrameworkConstants.PAY_CHECKOUT_H2));
        Assert.assertEquals(WebUI.getPageTitle(), "Checkout | Learntastic");

        WebUI.switchToFrameByElement(By.xpath(FrameworkConstants.PAY_IFRAME_SECURE_PAYMENT));
        WebUI.waitForPageLoaded();
        WebUI.setText(By.xpath(FrameworkConstants.PAY_CARD_NUMBER_INPUT), cardnumber);
        WebUI.setText(By.xpath(FrameworkConstants.PAY_CARD_EXPIRY_INPUT), expirationdate);
        WebUI.setText(By.xpath(FrameworkConstants.PAY_CARD_CVC_INPUT), securitycode);
    }

    public void country(String string) {
        // using id-based locator stored as plain id in FrameworkConstants
        WebUI.selectOptionByText(By.id(FrameworkConstants.PAY_COUNTRY_SELECT_ID), string);
    }

    public void paynowbutton() {
        WebUI.switchToDefaultContent();
        By payNow = By.xpath(FrameworkConstants.PAY_PAYNOW_SPAN);
        WebElement button = WebUI.waitForElementClickable(payNow, 15);

        WebUI.scrollToElementToBottom(button);
        JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();
        js.executeScript("arguments[0].click();", button);
        WebUI.waitForPageLoaded();
    }

    public void errorassertion() {
        WebUI.waitForElementPresent(By.xpath(FrameworkConstants.PAYMENT_MESSAGE_DIV));
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.PAYMENT_MESSAGE_DIV)),
                "Your card’s expiration year is in the past.");
    }
}
