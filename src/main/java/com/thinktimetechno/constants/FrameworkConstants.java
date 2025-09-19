/*
 * Copyright (c) 2022 Anh Tester
 * Automation Framework Selenium
 */

package com.thinktimetechno.constants;

import com.thinktimetechno.helpers.Helpers;
import com.thinktimetechno.helpers.PropertiesHelpers;
import com.thinktimetechno.utils.ReportUtils;

import java.io.File;

public final class FrameworkConstants {

    private FrameworkConstants() {
    }

    static {
        PropertiesHelpers.loadAllFiles();
        System.out.println("Data From FrameworkConstants: " + PropertiesHelpers.getProperties());
    }

    public static final String PROJECT_PATH = Helpers.getCurrentDir();
    public static final String EXCEL_DATA_FILE_PATH = PropertiesHelpers.getValue("EXCEL_DATA_FILE_PATH");
    public static final String JSON_DATA_FILE_PATH = PropertiesHelpers.getValue("JSON_DATA_FILE_PATH");

    public static final String BROWSER = PropertiesHelpers.getValue("BROWSER");
    public static final String URL_CRM = PropertiesHelpers.getValue("URL_CRM");
    public static final String REMOTE_URL = PropertiesHelpers.getValue("REMOTE_URL");
    public static final String REMOTE_PORT = PropertiesHelpers.getValue("REMOTE_PORT");
    public static final String PROJECT_NAME = PropertiesHelpers.getValue("PROJECT_NAME");
    public static final String REPORT_TITLE = PropertiesHelpers.getValue("REPORT_TITLE");
    public static final String EXTENT_REPORT_NAME = PropertiesHelpers.getValue("EXTENT_REPORT_NAME");
    public static final String EXTENT_REPORT_FOLDER = PropertiesHelpers.getValue("EXTENT_REPORT_FOLDER");
    public static final String EXPORT_VIDEO_PATH = PropertiesHelpers.getValue("EXPORT_VIDEO_PATH");
    public static final String EXPORT_CAPTURE_PATH = PropertiesHelpers.getValue("EXPORT_CAPTURE_PATH");
    public static final String SEND_REPORT_TO_TELEGRAM = PropertiesHelpers.getValue("SEND_REPORT_TO_TELEGRAM");
    public static final String TELEGRAM_TOKEN = PropertiesHelpers.getValue("TELEGRAM_TOKEN");
    public static final String TELEGRAM_CHATID = PropertiesHelpers.getValue("TELEGRAM_CHATID");
    public static final String AUTHOR = PropertiesHelpers.getValue("AUTHOR");
    public static final String TARGET = PropertiesHelpers.getValue("TARGET");
    public static final String HEADLESS = PropertiesHelpers.getValue("HEADLESS");
    public static final String OVERRIDE_REPORTS = PropertiesHelpers.getValue("OVERRIDE_REPORTS");
    public static final String OPEN_REPORTS_AFTER_EXECUTION = PropertiesHelpers.getValue("OPEN_REPORTS_AFTER_EXECUTION");
    public static final String SEND_EMAIL_TO_USERS = PropertiesHelpers.getValue("SEND_EMAIL_TO_USERS");
    public static final String SCREENSHOT_PASSED_STEPS = PropertiesHelpers.getValue("SCREENSHOT_PASSED_STEPS");
    public static final String SCREENSHOT_FAILED_STEPS = PropertiesHelpers.getValue("SCREENSHOT_FAILED_STEPS");
    public static final String SCREENSHOT_SKIPPED_STEPS = PropertiesHelpers.getValue("SCREENSHOT_SKIPPED_STEPS");
    public static final String SCREENSHOT_ALL_STEPS = PropertiesHelpers.getValue("SCREENSHOT_ALL_STEPS");
    public static final String ZIP_FOLDER = PropertiesHelpers.getValue("ZIP_FOLDER");
    public static final String ZIP_FOLDER_PATH = PropertiesHelpers.getValue("ZIP_FOLDER_PATH");
    public static final String ZIP_FOLDER_NAME = PropertiesHelpers.getValue("ZIP_FOLDER_NAME");
    public static final String VIDEO_RECORD = PropertiesHelpers.getValue("VIDEO_RECORD");

    public static final String LOCATE = PropertiesHelpers.getValue("LOCATE");

    public static final int WAIT_DEFAULT = Integer.parseInt(PropertiesHelpers.getValue("WAIT_DEFAULT"));
    public static final int WAIT_IMPLICIT = Integer.parseInt(PropertiesHelpers.getValue("WAIT_IMPLICIT"));
    public static final int WAIT_EXPLICIT = Integer.parseInt(PropertiesHelpers.getValue("WAIT_EXPLICIT"));
    public static final int WAIT_PAGE_LOADED = Integer.parseInt(PropertiesHelpers.getValue("WAIT_PAGE_LOADED"));
    public static final int WAIT_SLEEP_STEP = Integer.parseInt(PropertiesHelpers.getValue("WAIT_SLEEP_STEP"));
    public static final String ACTIVE_PAGE_LOADED = PropertiesHelpers.getValue("ACTIVE_PAGE_LOADED");

    public static final String EXTENT_REPORT_FOLDER_PATH = PROJECT_PATH + EXTENT_REPORT_FOLDER;
    public static final String EXTENT_REPORT_FILE_NAME = EXTENT_REPORT_NAME + ".html";
    public static String EXTENT_REPORT_FILE_PATH = EXTENT_REPORT_FOLDER_PATH + File.separator + EXTENT_REPORT_FILE_NAME;

    //Zip file for Report folder
    public static final String ZIPPED_EXTENT_REPORTS_FOLDER = EXTENT_REPORT_FOLDER + ".zip";

    public static final String YES = "yes";
    public static final String NO = "no";

    public static final String BOLD_START = "<b>";
    public static final String BOLD_END = "</b>";

    /* ICONS - START */

    public static final String ICON_SMILEY_PASS = "<i class='fa fa-smile-o' style='font-size:24px'></i>";
    public static final String ICON_SMILEY_SKIP = "<i class=\"fas fa-frown-open\"></i>";
    public static final String ICON_SMILEY_FAIL = "<i class='fa fa-frown-o' style='font-size:24px'></i>";

    public static final String ICON_OS_WINDOWS = "<i class='fa fa-windows' ></i>";
    public static final String ICON_OS_MAC = "<i class='fa fa-apple' ></i>";
    public static final String ICON_OS_LINUX = "<i class='fa fa-linux' ></i>";

    public static final String ICON_BROWSER_OPERA = "<i class=\"fa fa-opera\" aria-hidden=\"true\"></i>";
    public static final String ICON_BROWSER_EDGE = "<i class=\"fa fa-edge\" aria-hidden=\"true\"></i>";
    public static final String ICON_BROWSER_CHROME = "<i class=\"fa fa-chrome\" aria-hidden=\"true\"></i>";
    public static final String ICON_BROWSER_FIREFOX = "<i class=\"fa fa-firefox\" aria-hidden=\"true\"></i>";
    public static final String ICON_BROWSER_SAFARI = "<i class=\"fa fa-safari\" aria-hidden=\"true\"></i>";

    public static final String ICON_Navigate_Right = "<i class='fa fa-arrow-circle-right' ></i>";
    public static final String ICON_LAPTOP = "<i class='fa fa-laptop' style='font-size:18px'></i>";
    public static final String ICON_BUG = "<i class='fa fa-bug' ></i>";
    /* style="text-align:center;" */

    public static final String ICON_SOCIAL_GITHUB_PAGE_URL = "https://anhtester.com/";
    public static final String ICON_SOCIAL_LINKEDIN_URL = "https://www.linkedin.com/in/anhtester/";
    public static final String ICON_SOCIAL_GITHUB_URL = "https://github.com/anhtester";
    public static final String ICON_SOCIAL_LINKEDIN = "<a href='" + ICON_SOCIAL_LINKEDIN_URL
            + "'><i class='fa fa-linkedin-square' style='font-size:24px'></i></a>";
    public static final String ICON_SOCIAL_GITHUB = "<a href='" + ICON_SOCIAL_GITHUB_URL
            + "'><i class='fa fa-github-square' style='font-size:24px'></i></a>";

    public static final String ICON_CAMERA = "<i class=\"fa fa-camera\" aria-hidden=\"true\"></i>";

    public static final String ICON_BROWSER_PREFIX = "<i class=\"fa fa-";
    public static final String ICON_BROWSER_SUFFIX = "\" aria-hidden=\"true\"></i>";
    /* ICONS - END */
    
    //Locators for Learntastic SingleUser
    // ===== SingleUserRegistrationPage Locators =====
    public static final String REG_INPUT_EMAIL = PropertiesHelpers.getValue("REG_INPUT_EMAIL");
    public static final String REG_INPUT_PASSWORD = PropertiesHelpers.getValue("REG_INPUT_PASSWORD");
    public static final String REG_POLICY_BUTTON_NAME = PropertiesHelpers.getValue("REG_POLICY_BUTTON_NAME");
    public static final String REG_POLICY_BUTTON_ID = PropertiesHelpers.getValue("REG_POLICY_BUTTON_ID");
    public static final String REG_MOBILE_NO_NAME = PropertiesHelpers.getValue("REG_MOBILE_NO_NAME");
    public static final String REG_FIRST_NAME_BY_NAME = PropertiesHelpers.getValue("REG_FIRST_NAME_BY_NAME");
    public static final String REG_FIRST_NAME_BY_ID = PropertiesHelpers.getValue("REG_FIRST_NAME_BY_ID");
    public static final String REG_LAST_NAME = PropertiesHelpers.getValue("REG_LAST_NAME");
    public static final String REG_INVITE_CODE = PropertiesHelpers.getValue("REG_INVITE_CODE");
    public static final String REG_SIGNUP_BUTTON_NORMALIZE = PropertiesHelpers.getValue("REG_SIGNUP_BUTTON_NORMALIZE");
    public static final String REG_JOIN_FOR_FREE_BUTTON_DOT = PropertiesHelpers.getValue("REG_JOIN_FOR_FREE_BUTTON_DOT");
    public static final String REG_MODAL_CLOSE_BUTTON = PropertiesHelpers.getValue("REG_MODAL_CLOSE_BUTTON");
    public static final String REG_BUTTON_CLOSE_MODAL = PropertiesHelpers.getValue("REG_BUTTON_CLOSE_MODAL");
    public static final String REG_LOGIN_WITH_GOOGLE_SPAN = PropertiesHelpers.getValue("REG_LOGIN_WITH_GOOGLE_SPAN");
    public static final String REG_GMAIL_IDENTIFIER = PropertiesHelpers.getValue("REG_GMAIL_IDENTIFIER");
    public static final String REG_GMAIL_PASSWD = PropertiesHelpers.getValue("REG_GMAIL_PASSWD");
    public static final String REG_NEXT_SPAN = PropertiesHelpers.getValue("REG_NEXT_SPAN");
    public static final String REG_JOINFORFREE_HOMEDESC_BUTTON = PropertiesHelpers.getValue("REG_JOINFORFREE_HOMEDESC_BUTTON");
    public static final String REG_SIGNUP_START_LEARNING_P = PropertiesHelpers.getValue("REG_SIGNUP_START_LEARNING_P");
    public static final String REG_COMPANY_NAME = PropertiesHelpers.getValue("REG_COMPANY_NAME");
    public static final String REG_FIRST_EMAIL_INDEX1 = PropertiesHelpers.getValue("REG_FIRST_EMAIL_INDEX1");
    public static final String REG_GROUP_DISCOUNT_LINK = PropertiesHelpers.getValue("REG_GROUP_DISCOUNT_LINK");
    
    
    // LOGIN page locators
    public static final String LOGIN_MODAL_CLOSE_BUTTON = PropertiesHelpers.getValue("LOGIN_MODAL_CLOSE_BUTTON");
    public static final String LOGIN_INPUT_PASSWORD = PropertiesHelpers.getValue("LOGIN_INPUT_PASSWORD");
    public static final String LOGIN_BUTTON_LOGIN = PropertiesHelpers.getValue("LOGIN_BUTTON_LOGIN");
    public static final String LOGIN_INPUT_EMAIL_BY_ID = PropertiesHelpers.getValue("LOGIN_INPUT_EMAIL_BY_ID");
    public static final String LOGIN_BUTTON_CONTINUE = PropertiesHelpers.getValue("LOGIN_BUTTON_CONTINUE");
    public static final String LOGIN_YOUR_COURSES_SPAN = PropertiesHelpers.getValue("LOGIN_YOUR_COURSES_SPAN");
    public static final String LOGIN_FORGOT_PASSWORD_LINK = PropertiesHelpers.getValue("LOGIN_FORGOT_PASSWORD_LINK");
    public static final String LOGIN_FORGOT_TITLE_H3 = PropertiesHelpers.getValue("LOGIN_FORGOT_TITLE_H3");
    public static final String LOGIN_FORGOT_EMAIL_INPUT = PropertiesHelpers.getValue("LOGIN_FORGOT_EMAIL_INPUT");
    public static final String LOGIN_FORGOT_CONTINUE_BUTTON = PropertiesHelpers.getValue("LOGIN_FORGOT_CONTINUE_BUTTON");
    public static final String LOGIN_FORGOT_SUCCESS_P = PropertiesHelpers.getValue("LOGIN_FORGOT_SUCCESS_P");
    
 // CoursePage locators
    public static final String COURSE_START_LINK = PropertiesHelpers.getValue("COURSE_START_LINK");
    public static final String COURSE_CATALOG_LINK = PropertiesHelpers.getValue("COURSE_CATALOG_LINK");
    public static final String IFRAME_INTERACTIVE_FILE = PropertiesHelpers.getValue("IFRAME_INTERACTIVE_FILE");
    public static final String COURSE_START_COURSE_LINK = PropertiesHelpers.getValue("COURSE_START_COURSE_LINK");
    public static final String COURSE_QUIZ_LINK = PropertiesHelpers.getValue("COURSE_QUIZ_LINK");
    public static final String QUIZ_START_BUTTON = PropertiesHelpers.getValue("QUIZ_START_BUTTON");
    public static final String QUIZ_QUESTION_COUNTER = PropertiesHelpers.getValue("QUIZ_QUESTION_COUNTER");
    public static final String QUIZ_CONTINUE_BUTTON = PropertiesHelpers.getValue("QUIZ_CONTINUE_BUTTON");
    public static final String CHAPTER7_REPORTING_LINK = PropertiesHelpers.getValue("CHAPTER7_REPORTING_LINK");

    public static final String Q_OPTION_01 = PropertiesHelpers.getValue("Q_OPTION_01");
    public static final String Q_OPTION_02 = PropertiesHelpers.getValue("Q_OPTION_02");
    public static final String Q_OPTION_03 = PropertiesHelpers.getValue("Q_OPTION_03");
    public static final String Q_OPTION_04 = PropertiesHelpers.getValue("Q_OPTION_04");
    public static final String Q_OPTION_05 = PropertiesHelpers.getValue("Q_OPTION_05");
    public static final String Q_OPTION_06 = PropertiesHelpers.getValue("Q_OPTION_06");
    public static final String Q_OPTION_07 = PropertiesHelpers.getValue("Q_OPTION_07");
    public static final String Q_OPTION_08 = PropertiesHelpers.getValue("Q_OPTION_08");
    public static final String Q_OPTION_09 = PropertiesHelpers.getValue("Q_OPTION_09");
    public static final String Q_OPTION_10 = PropertiesHelpers.getValue("Q_OPTION_10");
    public static final String Q_OPTION_11 = PropertiesHelpers.getValue("Q_OPTION_11");
    public static final String Q_OPTION_12 = PropertiesHelpers.getValue("Q_OPTION_12");
    public static final String Q_OPTION_13 = PropertiesHelpers.getValue("Q_OPTION_13");

    public static final String QUIZ_RESULTS_H1 = PropertiesHelpers.getValue("QUIZ_RESULTS_H1");
    public static final String COURSE_EXIT_BUTTON = PropertiesHelpers.getValue("COURSE_EXIT_BUTTON");
    public static final String COURSE_SECTION_SPAN = PropertiesHelpers.getValue("COURSE_SECTION_SPAN");

    
    
    // DashboardPage locators
    public static final String DASH_SELECT_CATEGORY = PropertiesHelpers.getValue("DASH_SELECT_CATEGORY");
    public static final String DASH_SELECT_SUBCATEGORY = PropertiesHelpers.getValue("DASH_SELECT_SUBCATEGORY");
    public static final String DASH_BUTTON_SAVE_USER = PropertiesHelpers.getValue("DASH_BUTTON_SAVE_USER");
    public static final String DASH_TITLE_USER_CATEGORY = PropertiesHelpers.getValue("DASH_TITLE_USER_CATEGORY");
    public static final String DASH_TITLE_USER_SUBCATEGORY = PropertiesHelpers.getValue("DASH_TITLE_USER_SUBCATEGORY");
    public static final String DASH_LANG_SELECTOR = PropertiesHelpers.getValue("DASH_LANG_SELECTOR");
    public static final String DASH_LANG_ASSERT_BUSCAR = PropertiesHelpers.getValue("DASH_LANG_ASSERT_BUSCAR");
    public static final String DASH_SAVE_BUTTON_FIRST = PropertiesHelpers.getValue("DASH_SAVE_BUTTON_FIRST");
    public static final String DASH_SEARCH_BUTTON = PropertiesHelpers.getValue("DASH_SEARCH_BUTTON");
    public static final String DASH_SEARCH_INPUT = PropertiesHelpers.getValue("DASH_SEARCH_INPUT");
    public static final String DASH_COURSE_LINK_BY_TITLE = PropertiesHelpers.getValue("DASH_COURSE_LINK_BY_TITLE");
    public static final String DASH_THANKYOU_TITLE = PropertiesHelpers.getValue("DASH_THANKYOU_TITLE");
    public static final String DASH_COURSE_CATALOG_DIV = PropertiesHelpers.getValue("DASH_COURSE_CATALOG_DIV");
    public static final String DASH_STUDENT_FILTER_TITLE = PropertiesHelpers.getValue("DASH_STUDENT_FILTER_TITLE");
    public static final String DASH_THANKYOU_BUTTON = PropertiesHelpers.getValue("DASH_THANKYOU_BUTTON");
    public static final String DASH_TD_TITLE_DIV = PropertiesHelpers.getValue("DASH_TD_TITLE_DIV");
    public static final String DASH_COURSE_NAME_TH = PropertiesHelpers.getValue("DASH_COURSE_NAME_TH");
    public static final String DASH_STORE_PURCHASES_SPAN = PropertiesHelpers.getValue("DASH_STORE_PURCHASES_SPAN");
    public static final String DASH_PRODUCT_NAME_TH = PropertiesHelpers.getValue("DASH_PRODUCT_NAME_TH");
    public static final String DASH_PURCHASED_LABEL = PropertiesHelpers.getValue("DASH_PURCHASED_LABEL");
    public static final String DASH_GO_TO_LEARNING_LINK = PropertiesHelpers.getValue("DASH_GO_TO_LEARNING_LINK");
    public static final String DASH_DROPDOWN_USER_ACTION = PropertiesHelpers.getValue("DASH_DROPDOWN_USER_ACTION");
    public static final String DASH_USER_INFO_NAME_H3 = PropertiesHelpers.getValue("DASH_USER_INFO_NAME_H3");
    public static final String DASH_LOGOUT_BUTTON = PropertiesHelpers.getValue("DASH_LOGOUT_BUTTON");
    public static final String DASH_INVOICES_LINK = PropertiesHelpers.getValue("DASH_INVOICES_LINK");
    public static final String DASH_RESULT_DIV = PropertiesHelpers.getValue("DASH_RESULT_DIV");
    public static final String DASH_MORE_SPAN = PropertiesHelpers.getValue("DASH_MORE_SPAN");
    public static final String DASH_DOWNLOAD_CERT_LINK = PropertiesHelpers.getValue("DASH_DOWNLOAD_CERT_LINK");
    public static final String DASH_PURCHASE_CE_CERT_LINK = PropertiesHelpers.getValue("DASH_PURCHASE_CE_CERT_LINK");
    public static final String DASH_STORE_LINK = PropertiesHelpers.getValue("DASH_STORE_LINK");
    public static final String DASH_MODAL_CE_TITLE = PropertiesHelpers.getValue("DASH_MODAL_CE_TITLE");

    // popup questions
    public static final String DASH_RADIO_ANCC = PropertiesHelpers.getValue("DASH_RADIO_ANCC");
    public static final String DASH_POP_Q_1 = PropertiesHelpers.getValue("DASH_POP_Q_1");
    public static final String DASH_POP_Q_2 = PropertiesHelpers.getValue("DASH_POP_Q_2");
    public static final String DASH_POP_Q_3 = PropertiesHelpers.getValue("DASH_POP_Q_3");
    public static final String DASH_POP_Q_4 = PropertiesHelpers.getValue("DASH_POP_Q_4");
    public static final String DASH_POP_Q_5 = PropertiesHelpers.getValue("DASH_POP_Q_5");
    public static final String DASH_POP_Q_6 = PropertiesHelpers.getValue("DASH_POP_Q_6");
    public static final String DASH_POP_Q_7 = PropertiesHelpers.getValue("DASH_POP_Q_7");
    public static final String DASH_POP_Q_8 = PropertiesHelpers.getValue("DASH_POP_Q_8");
    public static final String DASH_POP_Q_9 = PropertiesHelpers.getValue("DASH_POP_Q_9");
    public static final String DASH_POP_Q_10 = PropertiesHelpers.getValue("DASH_POP_Q_10");
    public static final String DASH_POP_Q_11 = PropertiesHelpers.getValue("DASH_POP_Q_11");
    public static final String DASH_POP_Q_12 = PropertiesHelpers.getValue("DASH_POP_Q_12");

    public static final String DASH_SUBMIT_BUTTON = PropertiesHelpers.getValue("DASH_SUBMIT_BUTTON");
    public static final String DASH_VIRTUAL_REVIEW_LINK = PropertiesHelpers.getValue("DASH_VIRTUAL_REVIEW_LINK");
    public static final String DASH_DATE_SELECT_BUTTON = PropertiesHelpers.getValue("DASH_DATE_SELECT_BUTTON");
    public static final String DASH_DATE_DIV_CLICK = PropertiesHelpers.getValue("DASH_DATE_DIV_CLICK");
    public static final String DASH_NEXT_BUTTON = PropertiesHelpers.getValue("DASH_NEXT_BUTTON");

    public static final String DASH_FULL_NAME_INPUT = PropertiesHelpers.getValue("DASH_FULL_NAME_INPUT");
    public static final String DASH_EMAIL_INPUT = PropertiesHelpers.getValue("DASH_EMAIL_INPUT");
    public static final String DASH_INPUT_5_ID = PropertiesHelpers.getValue("DASH_INPUT_5_ID");
    public static final String DASH_TEXTAREA_R5 = PropertiesHelpers.getValue("DASH_TEXTAREA_R5");
    public static final String DASH_SCHEDULE_EVENT_BUTTON = PropertiesHelpers.getValue("DASH_SCHEDULE_EVENT_BUTTON");

    public static final String DASH_VIEWDETAIL_LINK = PropertiesHelpers.getValue("DASH_VIEWDETAIL_LINK");
    public static final String DASH_NEW_DETAIL_HEADER_H1 = PropertiesHelpers.getValue("DASH_NEW_DETAIL_HEADER_H1");

    // PaymentPage locators
    public static final String PAY_BTN_SUBMIT_CART = PropertiesHelpers.getValue("PAY_BTN_SUBMIT_CART");
    public static final String PAY_CHECKOUT_H2 = PropertiesHelpers.getValue("PAY_CHECKOUT_H2");
    public static final String PAY_IFRAME_SECURE_PAYMENT = PropertiesHelpers.getValue("PAY_IFRAME_SECURE_PAYMENT");
    public static final String PAY_CARD_NUMBER_INPUT = PropertiesHelpers.getValue("PAY_CARD_NUMBER_INPUT");
    public static final String PAY_CARD_EXPIRY_INPUT = PropertiesHelpers.getValue("PAY_CARD_EXPIRY_INPUT");
    public static final String PAY_CARD_CVC_INPUT = PropertiesHelpers.getValue("PAY_CARD_CVC_INPUT");
    public static final String PAY_COUNTRY_SELECT_ID = PropertiesHelpers.getValue("PAY_COUNTRY_SELECT_ID");
    public static final String PAY_PAYNOW_SPAN = PropertiesHelpers.getValue("PAY_PAYNOW_SPAN");
    public static final String PAYMENT_MESSAGE_DIV = PropertiesHelpers.getValue("PAYMENT_MESSAGE_DIV");

    // StorePage locators
    public static final String STORE_COMMON_TITLE = PropertiesHelpers.getValue("STORE_COMMON_TITLE");
    public static final String STORE_ITEM_3_COURSE_SELECT = PropertiesHelpers.getValue("STORE_ITEM_3_COURSE_SELECT");
    public static final String STORE_PRODUCT_3_SELECT = PropertiesHelpers.getValue("STORE_PRODUCT_3_SELECT");
    public static final String STORE_ITEM_3_BUTTON = PropertiesHelpers.getValue("STORE_ITEM_3_BUTTON");

    public static final String STORE_ITEM_4_COURSE_SELECT = PropertiesHelpers.getValue("STORE_ITEM_4_COURSE_SELECT");
    public static final String STORE_PRODUCT_4_SELECT = PropertiesHelpers.getValue("STORE_PRODUCT_4_SELECT");
    public static final String STORE_ITEM_4_BUTTON = PropertiesHelpers.getValue("STORE_ITEM_4_BUTTON");
    
    // InvoicePage locators
    public static final String INVOICE_COMMON_TITLE = PropertiesHelpers.getValue("INVOICE_COMMON_TITLE");
    public static final String INVOICE_SEARCH_INPUT = PropertiesHelpers.getValue("INVOICE_SEARCH_INPUT");
    public static final String INVOICE_SEARCH_BUTTON = PropertiesHelpers.getValue("INVOICE_SEARCH_BUTTON");
    public static final String INVOICE_ITEM_TD = PropertiesHelpers.getValue("INVOICE_ITEM_TD");
    public static final String INVOICE_DETAILS_BUTTON = PropertiesHelpers.getValue("INVOICE_DETAILS_BUTTON");
    public static final String INVOICE_MODAL_TITLE = PropertiesHelpers.getValue("INVOICE_MODAL_TITLE");
    public static final String INVOICE_DOWNLOAD_LINK = PropertiesHelpers.getValue("INVOICE_DOWNLOAD_LINK");
    public static final String INVOICE_CLOSE_BUTTON = PropertiesHelpers.getValue("INVOICE_CLOSE_BUTTON");

    // CartPage locators
    public static final String CART_ADD_BUTTON = PropertiesHelpers.getValue("CART_ADD_BUTTON");
    public static final String CART_CHECKOUT_LINK = PropertiesHelpers.getValue("CART_CHECKOUT_LINK");
    public static final String CART_MINI_TITLE_LINK = PropertiesHelpers.getValue("CART_MINI_TITLE_LINK");
    public static final String CART_TRASH_ICON = PropertiesHelpers.getValue("CART_TRASH_ICON");
    public static final String CART_EMPTY_MESSAGE_P = PropertiesHelpers.getValue("CART_EMPTY_MESSAGE_P");

    public static final String CART_BULK_UNLIMITED_BTN = PropertiesHelpers.getValue("CART_BULK_UNLIMITED_BTN");
    public static final String CART_MINI_CLOSE = PropertiesHelpers.getValue("CART_MINI_CLOSE");
    public static final String CART_BULK_DIABETES_BTN = PropertiesHelpers.getValue("CART_BULK_DIABETES_BTN");
    public static final String CART_UNLIMITED_LINK = PropertiesHelpers.getValue("CART_UNLIMITED_LINK");
    public static final String CART_DIABETES_LINK = PropertiesHelpers.getValue("CART_DIABETES_LINK");

    public static final String CART_VIRTUAL_MESSAGE = PropertiesHelpers.getValue("CART_VIRTUAL_MESSAGE");
    public static final String CART_COUPON_INPUT = PropertiesHelpers.getValue("CART_COUPON_INPUT");
    public static final String CART_APPLY_COUPON_BUTTON = PropertiesHelpers.getValue("CART_APPLY_COUPON_BUTTON");
    public static final String CART_COUPON_ERROR_SPAN = PropertiesHelpers.getValue("CART_COUPON_ERROR_SPAN");

    
    
    
      //Locators for Learntastic GroupUser
     // ===== CorporateRegistrationPage Locators =====
     public static final String GROUP_INPUT_EMAIL = PropertiesHelpers.getValue("GROUP_INPUT_EMAIL");
     public static final String GROUP_INPUT_PASSWORD = PropertiesHelpers.getValue("GROUP_INPUT_PASSWORD");
     public static final String GROUP_POLICY_BUTTON = PropertiesHelpers.getValue("GROUP_POLICY_BUTTON");
     public static final String GROUP_MOBILE_NO = PropertiesHelpers.getValue("GROUP_MOBILE_NO");
     public static final String GROUP_FIRST_NAME = PropertiesHelpers.getValue("GROUP_FIRST_NAME");
     public static final String GROUP_LAST_NAME = PropertiesHelpers.getValue("GROUP_LAST_NAME");
     public static final String GROUP_INVITE_CODE = PropertiesHelpers.getValue("GROUP_INVITE_CODE");
     public static final String GROUP_SIGNUP_BTN = PropertiesHelpers.getValue("GROUP_SIGNUP_BTN");
     public static final String GROUP_JOIN_FOR_FREE = PropertiesHelpers.getValue("GROUP_JOIN_FOR_FREE");
     public static final String GROUP_REG_POPUP = PropertiesHelpers.getValue("GROUP_REG_POPUP");
     public static final String GROUP_REG02_CLOSE = PropertiesHelpers.getValue("GROUP_REG02_CLOSE");
     public static final String GROUP_LOGIN_WITH_GOOGLE = PropertiesHelpers.getValue("GROUP_LOGIN_WITH_GOOGLE");
     public static final String GROUP_GOOGLE_EMAIL = PropertiesHelpers.getValue("GROUP_GOOGLE_EMAIL");
     public static final String GROUP_GOOGLE_NEXT = PropertiesHelpers.getValue("GROUP_GOOGLE_NEXT");
     public static final String GROUP_GOOGLE_PASSWORD = PropertiesHelpers.getValue("GROUP_GOOGLE_PASSWORD");
     public static final String GROUP_POPUP_CLOSE = PropertiesHelpers.getValue("GROUP_POPUP_CLOSE");
     public static final String GROUP_DISCOUNT = PropertiesHelpers.getValue("GROUP_DISCOUNT");
     public static final String GROUP_CHECKBOX_SELECTION = PropertiesHelpers.getValue("GROUP_CHECKBOX_SELECTION");
     public static final String GROUP_REGISTER_BUTTON = PropertiesHelpers.getValue("GROUP_REGISTER_BUTTON");
     public static final String GROUP_JOIN_FOR_FREE_POPUP = PropertiesHelpers.getValue("GROUP_JOIN_FOR_FREE_POPUP");
     public static final String GROUP_POPUP_ASSERTION = PropertiesHelpers.getValue("GROUP_POPUP_ASSERTION");
     public static final String GROUP_REGISTER_COMPANY = PropertiesHelpers.getValue("GROUP_REGISTER_COMPANY");
     public static final String GROUP_REGISTER_EMAIL = PropertiesHelpers.getValue("GROUP_REGISTER_EMAIL");
     public static final String GROUP_REGISTER_GETSTARTED = PropertiesHelpers.getValue("GROUP_REGISTER_GETSTARTED");
     public static final String GROUP_REGISTER_FNAME = PropertiesHelpers.getValue("GROUP_REGISTER_FNAME");
     public static final String GROUP_REGISTER_LNAME = PropertiesHelpers.getValue("GROUP_REGISTER_LNAME");
     public static final String GROUP_REGISTER_MOBILE = PropertiesHelpers.getValue("GROUP_REGISTER_MOBILE");
     public static final String GROUP_REGISTER_PASSWORD = PropertiesHelpers.getValue("GROUP_REGISTER_PASSWORD");
     public static final String GROUP_REGISTER_NEXT = PropertiesHelpers.getValue("GROUP_REGISTER_NEXT");
     public static final String GROUP_REGISTER_INDUSTRY = PropertiesHelpers.getValue("GROUP_REGISTER_INDUSTRY");
     public static final String GROUP_REGISTER_PROFESSION = PropertiesHelpers.getValue("GROUP_REGISTER_PROFESSION");

     // Corporate Payment Page Locators
     public static final String BTN_SUBMIT_CART = PropertiesHelpers.getValue("BTN_SUBMIT_CART");
     public static final String GROUP_CHECKOUT_TITLE = PropertiesHelpers.getValue("GROUP_CHECKOUT_TITLE");
     public static final String GROUP_IFRAME_SECURE_PAYMENT = PropertiesHelpers.getValue("GROUP_IFRAME_SECURE_PAYMENT");
     public static final String GROUP_INPUT_CARD_NUMBER = PropertiesHelpers.getValue("GROUP_INPUT_CARD_NUMBER");
     public static final String GROUP_INPUT_EXPIRY = PropertiesHelpers.getValue("GROUP_INPUT_EXPIRY");
     public static final String GROUP_INPUT_CVC = PropertiesHelpers.getValue("GROUP_INPUT_CVC");
     public static final String GROUP_SELECT_COUNTRY = PropertiesHelpers.getValue("GROUP_SELECT_COUNTRY");
     public static final String GROUP_BTN_PAY_NOW = PropertiesHelpers.getValue("GROUP_BTN_PAY_NOW");
     public static final String GROUP_TITLE_THANK_YOU = PropertiesHelpers.getValue("GROUP_TITLE_THANK_YOU");
     public static final String GROUP_MSG_PAYMENT_ERROR = PropertiesHelpers.getValue("GROUP_MSG_PAYMENT_ERROR");
     public static final String GROUP_BTN_DASHBOARD = PropertiesHelpers.getValue("GROUP_BTN_DASHBOARD");

     // Corporate Login Page Locators
     public static final String GROUP_MODAL_CLOSE = PropertiesHelpers.getValue("GROUP_MODAL_CLOSE");
     public static final String GROUP_INPUT_EMAIL1 = PropertiesHelpers.getValue("GROUP_INPUT_EMAIL");
     public static final String GROUP_BTN_CONTINUE = PropertiesHelpers.getValue("GROUP_BTN_CONTINUE");
     public static final String GROUP_INPUT_PASSWORD1 = PropertiesHelpers.getValue("GROUP_INPUT_PASSWORD");
     public static final String GROUP_BTN_LOGIN = PropertiesHelpers.getValue("GROUP_BTN_LOGIN");
     public static final String GROUP_TITLE_STUDENT = PropertiesHelpers.getValue("GROUP_TITLE_STUDENT");
     public static final String GROUP_LINK_FORGOT_PASSWORD = PropertiesHelpers.getValue("GROUP_LINK_FORGOT_PASSWORD");
     public static final String GROUP_TITLE_PASSWORD_RECOVERY = PropertiesHelpers.getValue("GROUP_TITLE_PASSWORD_RECOVERY");
     public static final String GROUP_INPUT_RECOVERY_EMAIL = PropertiesHelpers.getValue("GROUP_INPUT_RECOVERY_EMAIL");
     public static final String GROUP_BTN_CONTINUE_RECOVERY = PropertiesHelpers.getValue("GROUP_BTN_CONTINUE_RECOVERY");
     public static final String GROUP_SUCCESS_MSG = PropertiesHelpers.getValue("GROUP_SUCCESS_MSG");


     // Corporate Invoice Page Locators
     public static final String GROUP_INVOICE_DYNAMIC = PropertiesHelpers.getValue("GROUP_INVOICE_DYNAMIC");
     public static final String GROUP_SEARCH_NAME = PropertiesHelpers.getValue("GROUP_SEARCH_NAME");
     public static final String GROUP_COURSE_NAME = PropertiesHelpers.getValue("GROUP_COURSE_NAME");
     public static final String GROUP_VIEW_INVOICE = PropertiesHelpers.getValue("GROUP_VIEW_INVOICE");
     public static final String GROUP_POPUP_INVOICE_TO = PropertiesHelpers.getValue("GROUP_POPUP_INVOICE_TO");
     public static final String GROUP_BTN_DOWNLOAD = PropertiesHelpers.getValue("GROUP_BTN_DOWNLOAD");
     public static final String GROUP_BTN_CLOSE = PropertiesHelpers.getValue("GROUP_BTN_CLOSE");
     public static final String GROUP_BTN_COMPLETE_PAYMENT = PropertiesHelpers.getValue("GROUP_BTN_COMPLETE_PAYMENT");

     // Corporate Employee Page Locators
     public static final String GROUP_TITLE_EMPLOYEES = PropertiesHelpers.getValue("GROUP_TITLE_EMPLOYEES");
     public static final String GROUP_STATUS_DROPDOWN = PropertiesHelpers.getValue("GROUP_STATUS_DROPDOWN");
     public static final String GROUP_LABEL_WAITING = PropertiesHelpers.getValue("GROUP_LABEL_WAITING");
     public static final String GROUP_SPAN_INVITED = PropertiesHelpers.getValue("GROUP_SPAN_INVITED");
     public static final String GROUP_LINK_EMPLOYEES = PropertiesHelpers.getValue("GROUP_LINK_EMPLOYEES");
     public static final String GROUP_TOTAL_STUDENT_COUNT = PropertiesHelpers.getValue("GROUP_TOTAL_STUDENT_COUNT");
     public static final String GROUP_TOTAL_RECORDS_COUNT = PropertiesHelpers.getValue("GROUP_TOTAL_RECORDS_COUNT");
     public static final String GROUP_INPUT_KEYWORD = PropertiesHelpers.getValue("GROUP_INPUT_KEYWORD");
     public static final String GROUP_BTN_SEARCH = PropertiesHelpers.getValue("GROUP_BTN_SEARCH");
     public static final String GROUP_SEARCH_RESULT_EMAIL = PropertiesHelpers.getValue("GROUP_SEARCH_RESULT_EMAIL");
     public static final String GROUP_SEARCH_RESULT_NAME = PropertiesHelpers.getValue("GROUP_SEARCH_RESULT_NAME");


     // Corporate Distribution Page Locators
     public static final String GROUP_TITLE_COURSE_DISTRIBUTION = PropertiesHelpers.getValue("GROUP_TITLE_COURSE_DISTRIBUTION");
     public static final String GROUP_CODE_UNUSED = PropertiesHelpers.getValue("GROUP_CODE_UNUSED");
     public static final String GROUP_BTN_ASSIGN_CODE = PropertiesHelpers.getValue("GROUP_BTN_ASSIGN_CODE");
     public static final String GROUP_DROPDOWN_PURCHASE_CODE = PropertiesHelpers.getValue("GROUP_DROPDOWN_PURCHASE_CODE");
     public static final String GROUP_INPUT_SELECT2_SEARCH = PropertiesHelpers.getValue("GROUP_INPUT_SELECT2_SEARCH");
     public static final String GROUP_OPTION_CODE_LIST = PropertiesHelpers.getValue("GROUP_OPTION_CODE_LIST");
     public static final String GROUP_DROPDOWN_SELECT_EMPLOYEE = PropertiesHelpers.getValue("GROUP_DROPDOWN_SELECT_EMPLOYEE");
     public static final String GROUP_BTN_SAVE_CODE = PropertiesHelpers.getValue("GROUP_BTN_SAVE_CODE");
     public static final String GROUP_ASSERT_ACTIVE_EMPLOYEE = PropertiesHelpers.getValue("GROUP_ASSERT_ACTIVE_EMPLOYEE");
     public static final String GROUP_ASSERT_TOTAL_CERTIFICATION = PropertiesHelpers.getValue("GROUP_ASSERT_TOTAL_CERTIFICATION");
     public static final String GROUP_ASSERT_EMPLOYEE_ROW = PropertiesHelpers.getValue("GROUP_ASSERT_EMPLOYEE_ROW");
     public static final String GROUP_DIS_INPUT_KEYWORD = PropertiesHelpers.getValue("GROUP_INPUT_KEYWORD");
     public static final String GROUP_DIS_BTN_SEARCH = PropertiesHelpers.getValue("GROUP_BTN_SEARCH");


     // Corporate Dashboard Page Locators
     public static final String GROUP_TITLE_DASHBOARD = PropertiesHelpers.getValue("GROUP_TITLE_DASHBOARD");
     public static final String GROUP_DROPDOWN_CATEGORY = PropertiesHelpers.getValue("GROUP_DROPDOWN_CATEGORY");
     public static final String GROUP_DROPDOWN_SUBCATEGORY = PropertiesHelpers.getValue("GROUP_DROPDOWN_SUBCATEGORY");
     public static final String GROUP_TEXT_CATEGORY = PropertiesHelpers.getValue("GROUP_TEXT_CATEGORY");
     public static final String GROUP_TEXT_SUBCATEGORY = PropertiesHelpers.getValue("GROUP_TEXT_SUBCATEGORY");
     public static final String GROUP_DROPDOWN_LANGUAGE = PropertiesHelpers.getValue("GROUP_DROPDOWN_LANGUAGE");
     public static final String GROUP_TEXT_PANEL = PropertiesHelpers.getValue("GROUP_TEXT_PANEL");
     public static final String GROUP_BUTTON_SAVE = PropertiesHelpers.getValue("GROUP_BUTTON_SAVE");
     public static final String GROUP_TEXT_PHYSICIANS = PropertiesHelpers.getValue("GROUP_TEXT_PHYSICIANS");
     public static final String GROUP_SEARCHBAR_COURSE = PropertiesHelpers.getValue("GROUP_SEARCHBAR_COURSE");
     public static final String GROUP_INPUT_COURSE = PropertiesHelpers.getValue("GROUP_INPUT_COURSE");
     public static final String GROUP_OPTION_COURSE = PropertiesHelpers.getValue("GROUP_OPTION_COURSE");
     public static final String GROUP_COURSE_TITLE = PropertiesHelpers.getValue("GROUP_COURSE_TITLE");
     public static final String GROUP_COURSE_CATALOG_LINK = PropertiesHelpers.getValue("GROUP_COURSE_CATALOG_LINK");
     public static final String GROUP_TITLE_COURSE_CATALOG = PropertiesHelpers.getValue("GROUP_TITLE_COURSE_CATALOG");
     public static final String GROUP_LINK_INVITE_BUTTON = PropertiesHelpers.getValue("GROUP_LINK_INVITE_BUTTON");
     public static final String GROUP_TEXT_INVITE_POPUP = PropertiesHelpers.getValue("GROUP_TEXT_INVITE_POPUP");
     public static final String GROUP_INPUT_INVITE_EMAIL = PropertiesHelpers.getValue("GROUP_INPUT_INVITE_EMAIL");
     public static final String GROUP_BUTTON_INVITE_SUBMIT = PropertiesHelpers.getValue("GROUP_BUTTON_INVITE_SUBMIT");
     public static final String GROUP_TEXT_INVITE_SUCCESS = PropertiesHelpers.getValue("GROUP_TEXT_INVITE_SUCCESS");
     public static final String GROUP_LINK_PENDING_INVITE = PropertiesHelpers.getValue("GROUP_LINK_PENDING_INVITE");
     public static final String GROUP_DROPDOWN_PROFILE = PropertiesHelpers.getValue("GROUP_DROPDOWN_PROFILE");
     public static final String GROUP_TEXT_PROFILE_NAME = PropertiesHelpers.getValue("GROUP_TEXT_PROFILE_NAME");
     public static final String GROUP_LINK_LOGOUT = PropertiesHelpers.getValue("GROUP_LINK_LOGOUT");
     public static final String GROUP_DISTRIBUTION = PropertiesHelpers.getValue("GROUP_LINK_PURCHASED_CODE");
     public static final String GROUP_LINK_TOTAL_CERTIFICATION = PropertiesHelpers.getValue("GROUP_LINK_TOTAL_CERTIFICATION");



  // Corporate Cart Page Locators
     public static final String GROUP_BUTTON_ADD_TO_CART = PropertiesHelpers.getValue("GROUP_BUTTON_ADD_TO_CART");
     public static final String GROUP_BUTTON_PROCEED_TO_CHECKOUT = PropertiesHelpers.getValue("GROUP_BUTTON_PROCEED_TO_CHECKOUT");
     public static final String GROUP_TEXT_ELDER_CARE = PropertiesHelpers.getValue("GROUP_TEXT_ELDER_CARE");
     public static final String GROUP_BUTTON_ADD_TO_CART_BY_NAME = PropertiesHelpers.getValue("GROUP_BUTTON_ADD_TO_CART_BY_NAME");
     public static final String GROUP_LIST_CART_COURSES = PropertiesHelpers.getValue("GROUP_LIST_CART_COURSES");
     public static final String GROUP_TEXT_CART_ITEM = PropertiesHelpers.getValue("GROUP_TEXT_CART_ITEM");
     public static final String GROUP_BUTTON_REMOVE_ITEM = PropertiesHelpers.getValue("GROUP_BUTTON_REMOVE_ITEM");
     public static final String GROUP_TEXT_EMPTY_CART = PropertiesHelpers.getValue("GROUP_TEXT_EMPTY_CART");
     public static final String GROUP_LINK_PAY_LATER = PropertiesHelpers.getValue("GROUP_LINK_PAY_LATER");
     public static final String GROUP_INPUT_DISCOUNT_CODE = PropertiesHelpers.getValue("GROUP_INPUT_DISCOUNT_CODE");
     public static final String GROUP_BUTTON_APPLY_DISCOUNT = PropertiesHelpers.getValue("GROUP_BUTTON_APPLY_DISCOUNT");


    public static String getExtentReportFilePath() {
//        if (EXTENT_REPORT_FILE_PATH.isEmpty()) {
            EXTENT_REPORT_FILE_PATH = ReportUtils.createExtentReportPath();
//        }
        return EXTENT_REPORT_FILE_PATH;
	}

}
