package com.thinktimetechno.projects.website.pages;

import org.openqa.selenium.By;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.keywords.WebUI;

public class CoursePage {

    public void startcourse() {
        WebUI.clickElement(By.xpath(FrameworkConstants.COURSE_START_LINK));
    }

    public void coursepage() {
        WebUI.waitForPageLoaded();
        WebUI.waitForElementPresent(By.xpath(FrameworkConstants.COURSE_CATALOG_LINK), 0);
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.COURSE_CATALOG_LINK)), "Course Catalog");
    }

    public void coursematerial() {
        WebUI.switchToWindowOrTabByUrl(
                "https://staging-lms.gitview.net/courses/understanding-mental-illness-for-all-healthcare-professionals-integrating-physical-and-mental-health-care/file/191/showHtml");

        Assert.assertEquals(WebUI.getPageTitle(), "Course-Section | Learntastic");
    }

    public void quizbutton() throws InterruptedException {
        WebUI.switchToFrameByElement(By.xpath(FrameworkConstants.IFRAME_INTERACTIVE_FILE));
        WebUI.switchToFrameByIdOrName("content-frame");

        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.COURSE_START_COURSE_LINK));
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.COURSE_QUIZ_LINK));
    }

    public void startquizbutton() {
        WebUI.clickElement(By.xpath(FrameworkConstants.QUIZ_START_BUTTON));
    }

    public void questions() {
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.QUIZ_QUESTION_COUNTER)), "01/13");
    }

    public void quizattend() throws InterruptedException {
        for (int i = 0; i < 13; i++) {
            if (i == 0) {
                WebUI.waitForElementVisible(By.xpath(FrameworkConstants.QUIZ_QUESTION_COUNTER.replace("2", "01")), 30);
                // select option 1
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.Q_OPTION_01));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.QUIZ_CONTINUE_BUTTON));
            } else if (i == 1) {
            	WebUI.waitForPageLoaded();
                WebUI.waitForElementVisible(By.xpath(FrameworkConstants.QUIZ_QUESTION_COUNTER.replace("2", "02")), 30);
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.Q_OPTION_02));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.QUIZ_CONTINUE_BUTTON));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.CHAPTER7_REPORTING_LINK));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.COURSE_QUIZ_LINK));
            } else if (i == 2) {
            	WebUI.waitForPageLoaded();
                WebUI.waitForElementVisible(By.xpath(FrameworkConstants.QUIZ_QUESTION_COUNTER.replace("2", "03")), 30);
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.Q_OPTION_03));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.QUIZ_CONTINUE_BUTTON));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.CHAPTER7_REPORTING_LINK));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.COURSE_QUIZ_LINK));
            } else if (i == 3) {
            	WebUI.waitForPageLoaded();
                WebUI.waitForElementVisible(By.xpath(FrameworkConstants.QUIZ_QUESTION_COUNTER.replace("2", "04")), 30);
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.Q_OPTION_04));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.QUIZ_CONTINUE_BUTTON));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.CHAPTER7_REPORTING_LINK));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.COURSE_QUIZ_LINK));
            } else if (i == 4) {
            	WebUI.waitForPageLoaded();
                WebUI.waitForElementVisible(By.xpath(FrameworkConstants.QUIZ_QUESTION_COUNTER.replace("2", "05")), 30);
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.Q_OPTION_05));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.QUIZ_CONTINUE_BUTTON));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.CHAPTER7_REPORTING_LINK));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.COURSE_QUIZ_LINK));
            } else if (i == 5) {
            	WebUI.waitForPageLoaded();
                WebUI.waitForElementVisible(By.xpath(FrameworkConstants.QUIZ_QUESTION_COUNTER.replace("2", "06")), 30);
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.Q_OPTION_06));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.QUIZ_CONTINUE_BUTTON));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.CHAPTER7_REPORTING_LINK));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.COURSE_QUIZ_LINK));
            } else if (i == 6) {
            	WebUI.waitForPageLoaded();
                WebUI.waitForElementVisible(By.xpath(FrameworkConstants.QUIZ_QUESTION_COUNTER.replace("2", "07")), 30);
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.Q_OPTION_07));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.QUIZ_CONTINUE_BUTTON));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.CHAPTER7_REPORTING_LINK));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.COURSE_QUIZ_LINK));
            } else if (i == 7) {
            	WebUI.waitForPageLoaded();
                WebUI.waitForElementVisible(By.xpath(FrameworkConstants.QUIZ_QUESTION_COUNTER.replace("2", "08")), 30);
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.Q_OPTION_08));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.QUIZ_CONTINUE_BUTTON));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.CHAPTER7_REPORTING_LINK));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.COURSE_QUIZ_LINK));
            } else if (i == 8) {
            	WebUI.waitForPageLoaded();
                WebUI.waitForElementVisible(By.xpath(FrameworkConstants.QUIZ_QUESTION_COUNTER.replace("2", "09")), 30);
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.Q_OPTION_09));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.QUIZ_CONTINUE_BUTTON));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.CHAPTER7_REPORTING_LINK));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.COURSE_QUIZ_LINK));
            } else if (i == 9) {
            	WebUI.waitForPageLoaded();
                WebUI.waitForElementVisible(By.xpath(FrameworkConstants.QUIZ_QUESTION_COUNTER.replace("2", "10")), 30);
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.Q_OPTION_10));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.QUIZ_CONTINUE_BUTTON));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.CHAPTER7_REPORTING_LINK));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.COURSE_QUIZ_LINK));
            } else if (i == 10) {
            	WebUI.waitForPageLoaded();
                WebUI.waitForElementVisible(By.xpath(FrameworkConstants.QUIZ_QUESTION_COUNTER.replace("2", "11")), 30);
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.Q_OPTION_11));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.QUIZ_CONTINUE_BUTTON));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.CHAPTER7_REPORTING_LINK));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.COURSE_QUIZ_LINK));
            } else if (i == 11) {
            	WebUI.waitForPageLoaded();
                WebUI.waitForElementVisible(By.xpath(FrameworkConstants.QUIZ_QUESTION_COUNTER.replace("2", "12")), 30);
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.Q_OPTION_12));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.QUIZ_CONTINUE_BUTTON));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.CHAPTER7_REPORTING_LINK));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.COURSE_QUIZ_LINK));
            } else if (i == 12) {
            	WebUI.waitForPageLoaded();
                WebUI.waitForElementVisible(By.xpath(FrameworkConstants.QUIZ_QUESTION_COUNTER.replace("2", "13")), 30);
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.Q_OPTION_13));
                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.QUIZ_CONTINUE_BUTTON));
            }
        }
    }

    public void scoreassertion() {
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.QUIZ_RESULTS_H1)), "Quiz Results");
    }

    public void exitcoursebutton() {
        WebUI.clickElement(By.xpath(FrameworkConstants.COURSE_EXIT_BUTTON));
    }

    public void coursepage1() {
        WebUI.waitForPageLoaded();
        WebUI.waitForElementPresent(By.xpath(FrameworkConstants.COURSE_SECTION_SPAN), 10);
        Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.COURSE_SECTION_SPAN)), "Course Section");
    }

    public void coursematerial1() {
        WebUI.switchToWindowOrTabByUrl(
                "https://staging-lms.gitview.net/courses/bloodborne-pathogens/file/657/showHtml");

        Assert.assertEquals(WebUI.getPageTitle(), "Course Section | Learntastic");
    }
}
