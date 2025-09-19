package com.thinktimetechno.projects.website.pages;

import org.openqa.selenium.By;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.keywords.WebUI;

public class StorePage {

    public void assertion() {
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.STORE_COMMON_TITLE)), "Learntastic Store");
    }

    public void storeitem() {
        WebUI.selectOptionByValue(By.xpath(FrameworkConstants.STORE_ITEM_3_COURSE_SELECT), "3001");
    }

    public void quantity() {
        // original behavior: select by name then click button
        WebUI.selectOptionByValue(By.xpath(FrameworkConstants.STORE_PRODUCT_3_SELECT), "3001");
        WebUI.clickElement(By.xpath(FrameworkConstants.STORE_ITEM_3_BUTTON));
        WebUI.waitForPageLoaded();
    }

    public void storeitem1() {
        WebUI.selectOptionByValue(By.xpath(FrameworkConstants.STORE_ITEM_4_COURSE_SELECT), "3001");
    }

    public void quantity1() {
        WebUI.selectOptionByValue(By.xpath(FrameworkConstants.STORE_PRODUCT_4_SELECT), "3001");
        WebUI.clickElement(By.xpath(FrameworkConstants.STORE_ITEM_4_BUTTON));
    }
}
