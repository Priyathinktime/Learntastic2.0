package com.thinktimetechno.projects.website.Multipages;

import org.openqa.selenium.By;
import org.testng.Assert;
import com.thinktimetechno.keywords.WebUI;
import com.thinktimetechno.constants.FrameworkConstants;

public class CorporateDistributionPage {
    private String code = "";

    public void assertion() {
        WebUI.waitForPageLoaded();
        Assert.assertTrue(WebUI.verifyPageTitleContains("Course Distribution | Learntastic"));
        code = WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_CODE_UNUSED));
    }

    public void assigncode() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_BTN_ASSIGN_CODE));
    }

    public void codesassign() {
        WebUI.waitForElementPresent(By.xpath(FrameworkConstants.GROUP_DROPDOWN_PURCHASE_CODE));
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_DROPDOWN_PURCHASE_CODE));
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_INPUT_SELECT2_SEARCH), code);

        String optionLocator = String.format(FrameworkConstants.GROUP_OPTION_CODE_LIST, code);
        WebUI.mouseHover(By.xpath(optionLocator));
        WebUI.pressENTER();

        WebUI.moveToElement(By.xpath(FrameworkConstants.GROUP_DROPDOWN_SELECT_EMPLOYEE));
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_DROPDOWN_SELECT_EMPLOYEE));
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_INPUT_SELECT2_SEARCH), "tester 002");
        WebUI.pressENTER();
    }

    public void save() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_DROPDOWN_PURCHASE_CODE));
        WebUI.waitForElementClickable(By.xpath(FrameworkConstants.GROUP_BTN_SAVE_CODE));
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_BTN_SAVE_CODE));
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_BTN_ASSIGN_CODE));
    }

    public void assertion1() {
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_ASSERT_ACTIVE_EMPLOYEE)), "tester 002");
    }

    public void assertiontotal() {
        int attempts = 0;
        boolean success = false;

        while (attempts < 3 && !success) {
            try {
                String actualText = WebUI.getTextElement(
                    By.xpath(FrameworkConstants.GROUP_ASSERT_TOTAL_CERTIFICATION)
                );
                Assert.assertEquals(actualText, "Total Certification");
                success = true; // ✅ test passed
            } catch (org.openqa.selenium.StaleElementReferenceException e) {
                System.out.println("Attempt " + (attempts + 1) + " failed due to StaleElementReferenceException. Retrying...");
            }
            attempts++;
        }

        if (!success) {
            throw new AssertionError("Failed to validate 'Total Certification' after multiple retries due to StaleElementReferenceException");
        }
    }


    public void searchbar() {
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_DIS_INPUT_KEYWORD), "tester 002");
    }

    public void button() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_DIS_BTN_SEARCH));
    }

    public void assertionemployee() {
        WebUI.waitForPageLoaded();
        String expectedText = "tester 002";
        String actualText = "";
        boolean isVerified = false;

        for (int i = 0; i < 3; i++) { // retry up to 3 times
            try {
                actualText = WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_ASSERT_EMPLOYEE_ROW));
                Assert.assertEquals(actualText, expectedText);
                isVerified = true;
                break; // success, exit loop
            } catch (org.openqa.selenium.StaleElementReferenceException e) {
                System.out.println("StaleElementReferenceException caught, retrying... Attempt " + (i + 1));
                WebUI.sleep(1000); // small wait before retry
            }
        }

        if (!isVerified) {
            Assert.fail("Failed to verify employee row text after retries. Last actual text: " + actualText);
        }
    }

}
