package com.thinktimetechno.projects.website.pages;

import org.openqa.selenium.By;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.keywords.WebUI;

public class CartPage {

    public void addtocart() {
        WebUI.clickElement(By.xpath(FrameworkConstants.CART_ADD_BUTTON));
    }

    public void checkoutbutton() {
        WebUI.clickElement(By.xpath(FrameworkConstants.CART_CHECKOUT_LINK));
    }

    public void cartassertion(String string) {
    	
    	
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.CART_MINI_TITLE_LINK)), string);
    }

    public void itemdelete() {
        WebUI.clickElement(By.xpath(FrameworkConstants.CART_TRASH_ICON));
    }

    public void emptycart() {
        String expected = "Cart is empty. Please add the courses to cart.";
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.CART_EMPTY_MESSAGE_P)), expected);
    }

    public void bulkpurchase() {
        WebUI.clickElement(By.xpath(FrameworkConstants.CART_BULK_UNLIMITED_BTN));
        WebUI.clickElement(By.xpath(FrameworkConstants.CART_MINI_CLOSE));
        WebUI.clickElement(By.xpath(FrameworkConstants.CART_BULK_DIABETES_BTN));
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.CART_UNLIMITED_LINK)),
                "Unlimited CE Subscriptions");
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.CART_DIABETES_LINK)),
                "Diabetes Care Package");
    }

    public void virtual() {
        Assert.assertEquals(
                WebUI.getTextElement(By.xpath(FrameworkConstants.CART_VIRTUAL_MESSAGE)),
                "A calendar invitation has been sent to your email address.");
    }

    public void discount(String string) {
        WebUI.setText(By.xpath(FrameworkConstants.CART_COUPON_INPUT), string);
        WebUI.clickElement(By.xpath(FrameworkConstants.CART_APPLY_COUPON_BUTTON));
    }

    public void error() {
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.CART_COUPON_ERROR_SPAN)),
                "Invalid coupon, make sure it is correct.");
    }
}
