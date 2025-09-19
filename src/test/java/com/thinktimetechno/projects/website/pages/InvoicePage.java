package com.thinktimetechno.projects.website.pages;

import org.openqa.selenium.By;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.keywords.WebUI;

public class InvoicePage {

    public void invoiceassertion() {
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.INVOICE_COMMON_TITLE)), "My Invoices");
    }

    public void search(String string) {
        WebUI.setText(By.xpath(FrameworkConstants.INVOICE_SEARCH_INPUT), string);
    }

    public void searchbutton() {
        WebUI.clickElement(By.xpath(FrameworkConstants.INVOICE_SEARCH_BUTTON));
    }

    public void invoiceassertion1() {
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.INVOICE_ITEM_TD)),
                "Healthcare, First Aid & Bloodborne Pathogens Combo");
    }

    public void details() {
        WebUI.clickElement(By.xpath(FrameworkConstants.INVOICE_DETAILS_BUTTON));
    }

    public void popupassertion() {
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.INVOICE_MODAL_TITLE)), "Invoice To");
    }

    public void downloadbutton() {
        WebUI.clickElement(By.xpath(FrameworkConstants.INVOICE_DOWNLOAD_LINK));
    }

    public void close() {
        WebUI.clickElement(By.xpath(FrameworkConstants.INVOICE_CLOSE_BUTTON));
    }
}
