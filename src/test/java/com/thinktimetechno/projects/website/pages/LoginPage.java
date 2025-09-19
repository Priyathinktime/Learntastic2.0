package com.thinktimetechno.projects.website.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.keywords.WebUI;

public class LoginPage {

    public void hiturl(String url) {
        WebUI.getURL(url);
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.LOGIN_MODAL_CLOSE_BUTTON));
    }

    public void password(String password) {
        WebUI.setText(By.xpath(FrameworkConstants.LOGIN_INPUT_PASSWORD), password);
        WebUI.clickElement(By.xpath(FrameworkConstants.LOGIN_BUTTON_LOGIN));
    }

    public void username(String username) {
        if (WebUI.verifyElementExists(By.xpath(FrameworkConstants.LOGIN_MODAL_CLOSE_BUTTON))) {
            WebUI.moveToElement(By.xpath(FrameworkConstants.LOGIN_MODAL_CLOSE_BUTTON));
            WebUI.clickElementWithJs(By.xpath(FrameworkConstants.LOGIN_MODAL_CLOSE_BUTTON));
        }

        WebUI.waitForElementClickable(By.xpath(FrameworkConstants.LOGIN_INPUT_EMAIL_BY_ID));

        // Use JS to set email
        WebUI.getJsExecutor().executeScript(
                "document.getElementById('email').value = '" + username.replace("'", "\\'") + "';");

        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.LOGIN_BUTTON_CONTINUE));
    }

    public void assertion() throws InterruptedException {
        WebUI.waitForPageLoaded();
        WebUI.waitForElementVisible(By.xpath(FrameworkConstants.LOGIN_YOUR_COURSES_SPAN));
        Assert.assertEquals(WebUI.getPageTitle(), "Purchased courses list | Learntastic");
    }

    public void forgotpassword() throws InterruptedException {
        try {
            WebUI.clickElement(By.xpath(FrameworkConstants.LOGIN_FORGOT_PASSWORD_LINK));
            WebUI.waitForPageLoaded();
            Assert.assertEquals(
                WebUI.getTextElement(By.xpath(FrameworkConstants.LOGIN_FORGOT_TITLE_H3)),
                "Password Recovery"
            );
        } catch (StaleElementReferenceException e) {
            Thread.sleep(5000); // small wait before retry
            WebUI.clickElement(By.xpath(FrameworkConstants.LOGIN_FORGOT_PASSWORD_LINK));
            
            Assert.assertEquals(
                WebUI.getTextElement(By.xpath(FrameworkConstants.LOGIN_FORGOT_TITLE_H3)),
                "Password Recovery"
            );
        }
    }

    public void recoverymail() {
        WebUI.setText(By.xpath(FrameworkConstants.LOGIN_FORGOT_EMAIL_INPUT), "shankar@thinktime.in");
        WebUI.waitForElementClickable(By.xpath(FrameworkConstants.LOGIN_FORGOT_CONTINUE_BUTTON));
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.LOGIN_FORGOT_CONTINUE_BUTTON));
    }

    public void successmessage() {
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.LOGIN_FORGOT_SUCCESS_P)),
                "To reset your password, please check your email");
    }

    public void assertion01() throws InterruptedException {
        WebUI.waitForPageLoaded();
        Assert.assertEquals(WebUI.getPageTitle(), "Dashboard | Learntastic");
    }
}
