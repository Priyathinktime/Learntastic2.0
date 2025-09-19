package com.thinktimetechno.projects.website.Multipages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import com.thinktimetechno.keywords.WebUI;
import com.thinktimetechno.constants.FrameworkConstants;

public class CorporateEmployeePage {

    public void PendingInviteassertion() {
        WebUI.waitForPageLoaded();    
        Assert.assertTrue(WebUI.verifyPageTitleContains("Employees | Learntastic"));
    }

    public void selectstatus() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_STATUS_DROPDOWN));
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_LABEL_WAITING)), "Waiting");
    }

    public void selectdesiredstatus(String string) {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_LABEL_WAITING));
        WebUI.waitForPageLoaded();
    }

    public void waitingassertion() {
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_SPAN_INVITED)), "Invited");
    }

    public void employees() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_LINK_EMPLOYEES));
    }

    public void employeelist() {
        String totalStudents = "# of records: " + WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_TOTAL_STUDENT_COUNT));
        String totalRecords = WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_TOTAL_RECORDS_COUNT));
        Assert.assertEquals(totalStudents, totalRecords);
    }

    public void emailsearch(String string) {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_INPUT_KEYWORD));
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_INPUT_KEYWORD), string);
    }

    public void search() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_BTN_SEARCH));
    }

    public void searchassertion() {
        String textValue = "";
        String inputValue = "";

        try {
            textValue = WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_SEARCH_RESULT_EMAIL));
        } catch (StaleElementReferenceException e) {
            textValue = WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_SEARCH_RESULT_EMAIL));
        }

        try {
            inputValue = WebUI.getAttributeElement(By.xpath(FrameworkConstants.GROUP_INPUT_KEYWORD), "value");
        } catch (StaleElementReferenceException e) {
            inputValue = WebUI.getAttributeElement(By.xpath(FrameworkConstants.GROUP_INPUT_KEYWORD), "value");
        }

        Assert.assertTrue(textValue.equalsIgnoreCase(inputValue),
                "Assertion failed → Expected: " + inputValue + " but found: " + textValue);
    }

    public void namesearch(String string) {
        try {
            WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_INPUT_KEYWORD));
            WebUI.setText(By.xpath(FrameworkConstants.GROUP_INPUT_KEYWORD), string);
        } catch (StaleElementReferenceException e) {
            // Retry once if stale
            WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_INPUT_KEYWORD));
            WebUI.setText(By.xpath(FrameworkConstants.GROUP_INPUT_KEYWORD), string);
        }
    }

    public void searchassertionname() {
        try {
            WebElement keywordInput = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.GROUP_INPUT_KEYWORD));
            String inputValue = keywordInput.getAttribute("value");

            String textValue1 = WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_SEARCH_RESULT_NAME));
            String textValue = textValue1.split("id:")[0].trim();

            Assert.assertEquals(inputValue, textValue, "Student name does not match search input value");
        } catch (org.openqa.selenium.StaleElementReferenceException e) {
            // Re-locate the element if it becomes stale
            WebElement keywordInput = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.GROUP_INPUT_KEYWORD));
            String inputValue = keywordInput.getAttribute("value");

            String textValue1 = WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_SEARCH_RESULT_NAME));
            String textValue = textValue1.split("id:")[0].trim();

            Assert.assertEquals(inputValue, textValue, "Student name does not match search input value");
        }
    }
}
