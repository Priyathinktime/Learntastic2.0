package com.thinktimetechno.projects.website.Multipages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.testng.Assert;
import com.thinktimetechno.keywords.WebUI;
import com.thinktimetechno.constants.FrameworkConstants;

public class CorporateInvoicePage {

    public void invoice(String string) {
        WebUI.clickElement(By.xpath(
            String.format(FrameworkConstants.GROUP_INVOICE_DYNAMIC, string)
        ));
    }

    public void invoiceassertion() {
        WebUI.waitForPageLoaded();
        Assert.assertTrue(WebUI.verifyPageTitleContains("Invoices | Learntastic"));
    }

    public void coursename(String string) {
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_SEARCH_NAME), string);
    }

    public void courseassertion() {
        WebUI.waitForPageLoaded();
        int attempts = 0;
        boolean success = false;

        while (attempts < 3 && !success) {
            try {
                String actualText = WebUI.getTextElement(
                    By.xpath(FrameworkConstants.GROUP_COURSE_NAME)
                );
                Assert.assertEquals(actualText, "PALS Certification & Recertification");
                success = true; // ✅ assertion passed
            } catch (org.openqa.selenium.StaleElementReferenceException e) {
                System.out.println("Attempt " + (attempts + 1) + 
                    " failed due to StaleElementReferenceException. Retrying...");
                WebUI.sleep(1); // small pause before retrying (optional)
            }
            attempts++;
        }

        if (!success) {
            throw new AssertionError(
                "Failed to validate 'PALS Certification & Recertification' after multiple retries due to stale element."
            );
        }
    }


    public void viewinvoice() {
        try {
            WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_VIEW_INVOICE));
        } catch (StaleElementReferenceException e) {
            // Retry if element went stale
            WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_VIEW_INVOICE));
        }
    }

    public void popupassertion() {
        WebUI.waitForPageLoaded();
        String actualText = WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_POPUP_INVOICE_TO)).trim();
        Assert.assertEquals(actualText, "Invoice To");
    }

    public void download() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_BTN_DOWNLOAD));
    }

    public void close() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_BTN_CLOSE));
    }

    public void completepayment() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_BTN_COMPLETE_PAYMENT));
    }
}
