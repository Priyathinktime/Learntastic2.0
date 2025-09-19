package com.thinktimetechno.projects.website.Multipages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import com.thinktimetechno.keywords.WebUI;
import com.thinktimetechno.constants.FrameworkConstants;

public class CorporateDashboardPage {

    public void categoryselection(String category) {
        WebUI.waitForElementPresent(By.id(FrameworkConstants.GROUP_DROPDOWN_CATEGORY));
        WebUI.selectOptionByText(By.id(FrameworkConstants.GROUP_DROPDOWN_CATEGORY), category);
    }

    public void subcategoryselection(String subcategory) {
        WebUI.waitForElementPresent(By.id(FrameworkConstants.GROUP_DROPDOWN_SUBCATEGORY));
        WebUI.selectOptionByText(By.id(FrameworkConstants.GROUP_DROPDOWN_SUBCATEGORY), subcategory);
    }
    public void course() {
        WebUI.waitForPageLoaded();
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_COURSE_CATALOG_LINK));
    }
    public void InviteEmaiInput() {
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_INPUT_INVITE_EMAIL), "Shankar@thinktime.in");
    }
    public void profile() {
        WebUI.clickElementWithJs(By.id(FrameworkConstants.GROUP_DROPDOWN_PROFILE));
    }

    public void profileassertion() {
        WebUI.waitForPageLoaded();
        WebUI.waitForElementVisible(By.xpath(FrameworkConstants.GROUP_TEXT_PROFILE_NAME), 15);
        String actualText = WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_TEXT_PROFILE_NAME)).trim();
        Assert.assertEquals(actualText, "Hi John abc");
    }
    public void distibution() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_DISTRIBUTION));
    }

    public void totalcertification() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_LINK_TOTAL_CERTIFICATION));
    }
 

    public void categoryassertion(String expectedCategory, String expectedSubcategory) {
        WebUI.reloadPage();
        String categoryText = WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_TEXT_CATEGORY));
        String subcategoryText = WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_TEXT_SUBCATEGORY));
        Assert.assertEquals(categoryText.trim(), expectedCategory);
        Assert.assertEquals(subcategoryText.trim(), expectedSubcategory);
    }

    public void languageselection(String language) {
        WebUI.waitForPageLoaded();
        WebUI.waitForElementVisible(By.xpath(FrameworkConstants.GROUP_DROPDOWN_LANGUAGE), 10);
        WebUI.selectOptionByText(By.xpath(FrameworkConstants.GROUP_DROPDOWN_LANGUAGE), language);
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_DROPDOWN_LANGUAGE));
    }

    public void languageassertion() {
        WebElement panelElement = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.GROUP_TEXT_PANEL));
        String panelText = panelElement.getText();
        Assert.assertEquals(panelText, "Panel", "The content did not change correctly.");
    }

    public void savebutton() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_BUTTON_SAVE));
    }

    public void categoryassertionPhysicians() {
        Assert.assertEquals(
            WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_TEXT_PHYSICIANS)),
            "Physicians -  Packages"
        );
    }

    public void coursesearch(String courseName) {
        WebElement searchbar = WebUI.getWebElement(By.xpath(FrameworkConstants.GROUP_SEARCHBAR_COURSE));
        WebUI.scrollToElementToTop(searchbar);
        searchbar.click();
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_INPUT_COURSE), courseName);

        WebUI.waitForElementVisible(By.xpath(FrameworkConstants.GROUP_OPTION_COURSE.replace("{0}", courseName)));
        WebElement listElement = WebUI.getWebElement(By.xpath(
            FrameworkConstants.GROUP_OPTION_COURSE.replace("{0}", courseName)
        ));
        listElement.click();
        WebUI.waitForPageLoaded();

        String courseTitle = WebUI.getTextElement(By.xpath(
            FrameworkConstants.GROUP_COURSE_TITLE.replace("{0}", courseName)
        )).trim();
        Assert.assertEquals(courseName, courseTitle);
    }

    public void openCourseCatalog() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_COURSE_CATALOG_LINK));
    }

    public void catalogassertion() {
        Assert.assertTrue(WebUI.verifyPageTitleContains(FrameworkConstants.GROUP_TITLE_COURSE_CATALOG));
    }

    public void invitebutton() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_LINK_INVITE_BUTTON));
    }

    public void invitepopupassertion() {
        Assert.assertEquals(
            WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_TEXT_INVITE_POPUP)),
            "Invite New Employee"
        );
    }

    public void inviteEmailInput(String email) {
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_INPUT_INVITE_EMAIL), email);
    }

    public void sendInvitebutton() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_BUTTON_INVITE_SUBMIT));
    }

    public void inviteSentassertion() {
        Assert.assertEquals(
            WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_TEXT_INVITE_SUCCESS)),
            "Success"
        );
    }

    public void openPendingInvite(String employeeName) {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_LINK_PENDING_INVITE.replace("{0}", employeeName)));
    }

    public void openProfileDropdown() {
        WebUI.clickElementWithJs(By.id(FrameworkConstants.GROUP_DROPDOWN_PROFILE));
    }

    public void profileassertion(String expectedProfileName) {
        String actualText = WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_TEXT_PROFILE_NAME)).trim();
        Assert.assertEquals(actualText, expectedProfileName);
    }

    public void logout() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_LINK_LOGOUT));
    }

    public void openDistribution() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_DISTRIBUTION));
    }

    public void openTotalCertification() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_LINK_TOTAL_CERTIFICATION));
    }
}
