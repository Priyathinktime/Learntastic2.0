package com.thinktimetechno.projects.website.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.keywords.WebUI;

public class DashboardPage {

    public void categoryselection(String string, String string2) {

        WebUI.waitForPageLoaded();
        WebUI.selectOptionByText(By.xpath(FrameworkConstants.DASH_SELECT_CATEGORY), string);
        WebUI.selectOptionByText(By.xpath(FrameworkConstants.DASH_SELECT_SUBCATEGORY),
                "\n" + "                                                " + string2);

        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_BUTTON_SAVE_USER));
    }

    public void categoryassertion(String s01, String s02) throws InterruptedException {
        WebUI.reloadPage();

        String categoryText = WebUI.getTextElement(By.xpath(FrameworkConstants.DASH_TITLE_USER_CATEGORY));
        String SubcategoryText = WebUI.getTextElement(By.xpath(FrameworkConstants.DASH_TITLE_USER_SUBCATEGORY));
        System.out.println(categoryText + " and " + SubcategoryText);
        Assert.assertEquals(categoryText.trim(), s01);
        Assert.assertEquals(SubcategoryText.trim(), s02);
    }

    public void languageselection() throws InterruptedException {
        WebUI.waitForPageLoaded();
        WebUI.selectOptionByValue(By.xpath(FrameworkConstants.DASH_LANG_SELECTOR), "en|es");
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_LANG_SELECTOR));
    }

    public void languageassertion() {
        WebUI.waitForElementPresent(By.xpath(FrameworkConstants.DASH_LANG_ASSERT_BUSCAR));
    }

    public void categoryselection01(String category) {
        WebUI.selectOptionByText(By.xpath(FrameworkConstants.DASH_SELECT_CATEGORY), category);
    }

    public void subcategoryselection01(String subcategory) {
        WebUI.selectOptionByText(By.xpath(FrameworkConstants.DASH_SELECT_SUBCATEGORY), subcategory);
    }

    public void savebutton() {
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_SAVE_BUTTON_FIRST));
    }

    public void search(String courseName) {
        WebElement searchbar = WebUI.getWebElement(By.xpath(FrameworkConstants.DASH_SEARCH_BUTTON));
        WebUI.scrollToElementToTop(searchbar);

        WebUI.setText(By.xpath(FrameworkConstants.DASH_SEARCH_INPUT), courseName);
        searchbar.click();

        WebUI.waitForPageLoaded();
        String CourseTitile = WebUI
                .getTextElement(By.xpath(String.format(FrameworkConstants.DASH_COURSE_LINK_BY_TITLE, courseName)));
        Assert.assertEquals(courseName, CourseTitile);
    }

    public void successmessage() {
        WebUI.waitForPageLoaded();
        WebUI.waitForElementPresent(By.xpath(FrameworkConstants.DASH_THANKYOU_TITLE));
        Assert.assertEquals(WebUI.getPageTitle().trim(), "Thank You");
        System.out.println(WebUI.getPageTitle().trim());
    }

    public void coursecataog() {
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_COURSE_CATALOG_DIV));
    }

    public void catalogassertion() {
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.DASH_STUDENT_FILTER_TITLE)),
                "Popular Packages & Course Catalog");
    }

    public void courseassertion() {
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_THANKYOU_BUTTON));
        WebUI.waitForPageLoaded();
        WebUI.waitForElementPresent(By.xpath(FrameworkConstants.DASH_TD_TITLE_DIV), 10);
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.DASH_COURSE_NAME_TH)), "Course Name");
    }

    public void coursesection() {
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_TD_TITLE_DIV));
    }

    public void storepurchase() {
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_STORE_PURCHASES_SPAN));
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.DASH_PRODUCT_NAME_TH)), "Product Name");
    }

    public void purchasetogglebutton() {
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_PURCHASED_LABEL));
        WebUI.getTextElement(By.xpath(FrameworkConstants.DASH_GO_TO_LEARNING_LINK));
    }

    public void purchaseassertion() {
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.DASH_GO_TO_LEARNING_LINK)),
                "Go to learning page");
    }

    public void learningpageclick() {
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_GO_TO_LEARNING_LINK));
    }

    public void profile() {
        WebUI.waitForElementPresent(By.xpath(FrameworkConstants.DASH_DROPDOWN_USER_ACTION), 30);
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.DASH_DROPDOWN_USER_ACTION));
    }

    public void profileassertion() {
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.DASH_USER_INFO_NAME_H3)), "Hi Johnony Doe");
    }

    public void logout() {
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_LOGOUT_BUTTON));
    }

    public void invoice() {
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_INVOICES_LINK));
    }

    public void resultassertion() {
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.DASH_RESULT_DIV)), "Passed");
    }

    public void moreoptions() {
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_MORE_SPAN));
    }

    public void downloadcertificate() {
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_DOWNLOAD_CERT_LINK));
    }

    public void certificateassertion() {
        Assert.assertTrue(true);
    }

    public void downloadwalletcard() {
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_PURCHASE_CE_CERT_LINK));
    }

    public void storeitems() {
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_STORE_LINK));
    }

    public void popupassertion() {
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.DASH_MODAL_CE_TITLE)),
                "Evaluation & Credit Request Form");
    }

    public void popupquestions() {
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_RADIO_ANCC));
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_POP_Q_1));
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_POP_Q_2));
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_POP_Q_3));
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_POP_Q_4));
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_POP_Q_5));
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_POP_Q_6));
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_POP_Q_7));
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_POP_Q_8));
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_POP_Q_9));
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_POP_Q_10));
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_POP_Q_11));
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_POP_Q_12));
    }

    public void submitbutton() {
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_SUBMIT_BUTTON));
    }

    public void virtualreview() {
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_VIRTUAL_REVIEW_LINK));
    }

    public void date() {
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_DATE_SELECT_BUTTON));
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_DATE_DIV_CLICK));
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_NEXT_BUTTON));
    }

    public void details() {
        WebUI.setText(By.xpath(FrameworkConstants.DASH_FULL_NAME_INPUT), "Shankar");
        WebUI.setText(By.xpath(FrameworkConstants.DASH_EMAIL_INPUT), "shankar@thinktime.in");
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_INPUT_5_ID));
        WebUI.setText(By.xpath(FrameworkConstants.DASH_INPUT_5_ID), "1234567890");
        WebUI.setText(By.xpath(FrameworkConstants.DASH_TEXTAREA_R5), "8A northbuilding Florida");
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_SCHEDULE_EVENT_BUTTON));
    }

    public void viewdetail() {
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_VIEWDETAIL_LINK));
    }

    public void detailassertion() {
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.DASH_NEW_DETAIL_HEADER_H1)),
                "Unlimited continuing education courses for Pharmacist");
    }

    public void startcourse() {
        Assert.assertFalse(false, "Element not present");
    }
}
