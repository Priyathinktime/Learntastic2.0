package com.thinktimetechno.projects.website.Multipages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.keywords.WebUI;

public class CorporateCartPage {

    public void addtocart() {
        WebUI.clickElement(By.xpath(
                FrameworkConstants.GROUP_BUTTON_ADD_TO_CART.replace("{0}", "")
        ));
    }

    public void proceedtocheckout() {
        By checkoutBtn = By.xpath(FrameworkConstants.GROUP_BUTTON_PROCEED_TO_CHECKOUT);

        int attempts = 0;
        while (attempts < 2) {
            try {
                WebUI.clickElement(checkoutBtn);
                break; // exit loop if successful
            } catch (StaleElementReferenceException e) {
                System.out.println("Stale element encountered, retrying... Attempt: " + (attempts + 1));
            }
            attempts++;
        }
    }

    public void bulkcourse() {
        WebUI.waitForPageLoaded();
        WebUI.scrollToElementToTop(By.xpath(FrameworkConstants.GROUP_TEXT_ELDER_CARE));
        addCourseToCart("Elder Care");
        addCourseToCart("Identifying and Reporting Child Abuse, Neglect, and Trafficking");
    }

    public void addCourseToCart(String courseName) {
        WebUI.getWebElement(By.xpath(
                FrameworkConstants.GROUP_BUTTON_ADD_TO_CART_BY_NAME.replace("{0}", courseName)
        )).click();
    }

    public void courseassertion() {
        List<WebElement> allCourses = WebUI.getWebElements(By.xpath(FrameworkConstants.GROUP_LIST_CART_COURSES));
        for (WebElement ele : allCourses) {
            String courseText = ele.getText().trim();
            if (courseText.equals("Elder Care") || courseText.equals("Identifying and Reporting Child Abuse, Neglect, and Trafficking")) {
                Assert.assertTrue(true);
            } else {
                Assert.fail("Unexpected course found in cart: " + courseText);
            }
        }
    }

    public void cartassertion(String courseName) {
        String actualCourse = WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_TEXT_CART_ITEM)).trim();
        Assert.assertEquals(actualCourse, courseName);
    }

    public void removeitem() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_BUTTON_REMOVE_ITEM));
    }

    public void emptycartassertion() {
        WebUI.waitForPageLoaded();
        boolean isCartEmpty = WebUI.verifyElementPresent(By.xpath(FrameworkConstants.GROUP_TEXT_EMPTY_CART));
        Assert.assertTrue(isCartEmpty, "The cart is not empty, course not deleted!");
    }

    public void paylater() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_LINK_PAY_LATER));
    }

    public void discountcode(String string) {
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_INPUT_DISCOUNT_CODE), string);
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_BUTTON_APPLY_DISCOUNT));
    }
}
