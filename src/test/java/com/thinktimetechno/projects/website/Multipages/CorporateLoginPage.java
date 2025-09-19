package com.thinktimetechno.projects.website.Multipages;

import org.openqa.selenium.By;
import org.testng.Assert;
import com.thinktimetechno.keywords.WebUI;
import com.thinktimetechno.constants.FrameworkConstants;

public class CorporateLoginPage {

    public void hiturl(String url) {
        WebUI.getURL(url);
    }

    public void password(String password) {
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_INPUT_PASSWORD1), password);
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_BTN_LOGIN));
    }

    public void username(String username) {
        if (WebUI.verifyElementExists(By.xpath(FrameworkConstants.GROUP_MODAL_CLOSE))) {
            WebUI.moveToElement(By.xpath(FrameworkConstants.GROUP_MODAL_CLOSE));
            WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_MODAL_CLOSE));
        }
        WebUI.waitForElementClickable(By.xpath(FrameworkConstants.GROUP_INPUT_EMAIL1));

        // Using JS executor for input
        WebUI.getJsExecutor().executeScript(
            "document.getElementById('email').value = '" + username.replace("'", "\\'") + "';"
        );

        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_BTN_CONTINUE));
    }

    public void assertion() {
        WebUI.waitForPageLoaded();
        WebUI.waitForElementVisible(By.xpath(FrameworkConstants.GROUP_TITLE_STUDENT));
        Assert.assertEquals(WebUI.getPageTitle(), "Purchased courses list | Learntastic");
    }

    public void forgotpassword() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_LINK_FORGOT_PASSWORD));
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_TITLE_PASSWORD_RECOVERY)),
                "Password Recovery");
    }

    public void recoverymail() {
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_INPUT_RECOVERY_EMAIL), "shankar@thinktime.in");
        WebUI.waitForElementClickable(By.xpath(FrameworkConstants.GROUP_BTN_CONTINUE_RECOVERY));
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_BTN_CONTINUE_RECOVERY));
    }

    public void successmessage() {
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_SUCCESS_MSG)),
                "To reset your password, please check your email");
    }

    public void assertion01() {
        WebUI.waitForPageLoaded();
        Assert.assertTrue(WebUI.verifyPageTitleContains("Dashboard | Learntastic"));
    }
}
