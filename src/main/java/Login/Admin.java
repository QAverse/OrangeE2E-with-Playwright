package Login;

import com.microsoft.playwright.Page;

public class Admin {
    Page page;
    //Constructor
    public Admin(Page page){
        this.page = page;
    }
    void Run(){
        page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/admin/viewSystemUsers");
        String currentUrl = page.url();
        System.out.println("currentURL : " + currentUrl);

        //Title Printing
        String Title = page.title();
        System.out.println("Title : " + Title);




//ADMIN MODULE BUG
//        page.click("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div.orangehrm-paper-container > div.orangehrm-header-container > button");
////        page.click("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div:nth-child(1) > div > div:nth-child(1) > div > div:nth-child(2) > div > div.oxd-select-text.oxd-select-text--focus > div.oxd-select-text-input");
////        page.click("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div:nth-child(1) > div > div:nth-child(1) > div > div:nth-child(2) > div > div.oxd-select-dropdown.--positon-bottom > div:nth-child(2)");
//        page.click("div.oxd-select-text");
//
//        // 2. Wait for dropdown options to be visible
////        page.waitForSelector("div.oxd-select-dropdown");
//
//        // 3. Click on the desired option (e.g., ESS)
//        page.click("div.oxd-select-option:has-text(\"Admin\")");
//
//        page.click("div.oxd-select-text:has-text('-- Select --')");
//        page.click("div.oxd-select-option:has-text('Disabled')");
//
//        page.fill("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div:nth-child(1) > div > div:nth-child(2) > div > div:nth-child(2) > div > div > input","James Butler");
//        page.fill("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div:nth-child(1) > div > div:nth-child(4) > div > div:nth-child(2) > input","Mohit");
//        page.fill("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div.oxd-form-row.user-password-row > div > div.oxd-grid-item.oxd-grid-item--gutters.user-password-cell > div > div:nth-child(2) > input","Mkmk021");
//        page.fill("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div.oxd-form-row.user-password-row > div > div:nth-child(2) > div > div:nth-child(2) > input","Mkmk021");
//        page.click("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div.oxd-form-actions > button.oxd-button.oxd-button--medium.oxd-button--secondary.orangehrm-left-space");

// BUG----> Search and filter
//          page.fill("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div.oxd-table-filter > div.oxd-table-filter-area > form > div.oxd-form-row > div > div:nth-child(1) > div > div:nth-child(2) > input","Admin");
//          page.click("div.oxd-select-text:has-text('-- Select --')");
//        page.click("div.oxd-select-option:has-text('ESS')");
//        page.fill("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div.oxd-table-filter > div.oxd-table-filter-area > form > div.oxd-form-row > div > div:nth-child(3) > div > div:nth-child(2) > div > div > input","Rahul Das");
//        page.click("div.oxd-select-text");
//        page.click("div.oxd-select-option:has-text('Enabled')");


//        Define job titles, pay grades, employment status
        //Assign Job titles
//        page.click("li.oxd-topbar-body-nav-tab:has-text('Job')");
        //page.click("a:has-text('Job Titles')");
//        page.click("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > div.orangehrm-header-container > div > button");
//        page.fill("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div:nth-child(1) > div > div:nth-child(2) > input","QA");
//        page.fill("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div:nth-child(2) > div > div:nth-child(2) > textarea","Test automation");
//        page.fill("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div:nth-child(4) > div > div:nth-child(2) > textarea","good");
//        page.click("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div.oxd-form-actions > button.oxd-button.oxd-button--medium.oxd-button--secondary.orangehrm-left-space");

        //pay grades
       // page.locator("a:has-text('Pay Grades')").click();
//        page.locator("text=Pay Grades").click();
//        page.click("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > div.orangehrm-header-container > div > button");
//        page.fill("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div.oxd-form-row > div > div > div > div:nth-child(2) > input","nknknk");
//        page.click("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div.oxd-form-actions > button.oxd-button.oxd-button--medium.oxd-button--secondary.orangehrm-left-space");
//        page.click("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div:nth-child(2) > div > div.orangehrm-header-container > div > button");
//        page.click("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div:nth-child(2) > div > div.orangehrm-container > div > div.oxd-table-header > div > div:nth-child(1) > div > label");
//        page.locator("div.oxd-select-wrapper >> text=-- Select --").first().click();
//        page.locator("div.oxd-select-option >> text=AED - Utd. Arab Emir. Dirham").click();

        //Employment Status
//        page.locator("text=Job").click();
//        page.locator("a:has-text('Employment Status')").click();
//        page.click("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > div.orangehrm-header-container > div > button");
//        page.fill("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div.oxd-form-row > div > div:nth-child(2) > input","mike");
//        page.click("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div.oxd-form-actions > button.oxd-button.oxd-button--medium.oxd-button--secondary.orangehrm-left-space");

        //Manage organizational structure
            //General Information
//        page.locator("text=Organization").click();
//        page.locator("a:has-text('General Information')").click();
//        page.click("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > div > div > label > span");
//        page.fill("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div:nth-child(1) > div > div.oxd-grid-item.oxd-grid-item--gutters.organization-name-container > div > div:nth-child(2) > input","Orange");
//        page.locator("div.oxd-select-wrapper >> text=United States").first().click();
//        page.locator("div.oxd-select-option >> text=Algeria").click();
//        page.click("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div.oxd-form-actions > button");

            //Locations
//          page.locator("text=Organization").click();
//        page.locator("a:has-text('Locations')").click();
//        page.click("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div.orangehrm-paper-container > div.orangehrm-header-container > div > button");
//        page.fill("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div:nth-child(1) > div > div > div > div:nth-child(2) > input","Mohit");
//        page.locator("div.oxd-select-wrapper >> text=-- Select --").first().click();
//        page.locator("div.oxd-select-option >> text=American Samoa").click();
//        page.click("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div.oxd-form-actions > button.oxd-button.oxd-button--medium.oxd-button--secondary.orangehrm-left-space");

           //Structure
//        page.locator("text=Organization").click();
//        page.locator("a:has-text('Structure')").click();
//        page.click("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > div.orangehrm-header-container > div > label > span");
//        page.click("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > div.org-root-container > button");
//        page.fill("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div.oxd-overlay.oxd-overlay--flex.oxd-overlay--flex-centered > div > div > div > form > div:nth-child(1) > div > div:nth-child(2) > input","MK21");
//        page.fill("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div.oxd-overlay.oxd-overlay--flex.oxd-overlay--flex-centered > div > div > div > form > div:nth-child(2) > div > div:nth-child(2) > input","Mohit");
//        page.fill("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div.oxd-overlay.oxd-overlay--flex.oxd-overlay--flex-centered > div > div > div > form > div:nth-child(3) > div > div:nth-child(2) > textarea","mkmkmkmkmkmkmkmkm");
//        page.click("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div.oxd-overlay.oxd-overlay--flex.oxd-overlay--flex-centered > div > div > div > form > div.oxd-form-actions > button.oxd-button.oxd-button--medium.oxd-button--secondary.orangehrm-left-space");

        //Configure system settings( localization, email-- email is not working for now because of API issues )
          //Localization
//        page.locator("text=Configuration").click();
//        page.locator("a:has-text('Localization')").click();
//        page.locator("div.oxd-select-wrapper >> text=English (United States)").first().click();




































    }
}
