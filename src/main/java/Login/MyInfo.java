package Login;

import com.microsoft.playwright.Page;

public class MyInfo {
    Page page;

    //Constructor
    public MyInfo(Page page) {
        this.page = page;
    }

    void Start() {
        page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/admin/viewSystemUsers");
        String currentUrl = page.url();
        System.out.println("currentURL : " + currentUrl);

        //Title Printing
        String Title = page.title();
        System.out.println("Title : " + Title);
        //MY INFO MODULE
        //View and update Personal details
        page.locator("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-navigation > aside > nav > div.oxd-sidepanel-body > ul > li:nth-child(6) > a").click();
        page.fill("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[1]/div/div/div/div[2]/div[1]/div[2]/input", "Mohit");
        page.locator("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > div > div.orangehrm-edit-employee-content > div.orangehrm-horizontal-padding.orangehrm-vertical-padding > form > div:nth-child(3) > div:nth-child(1) > div:nth-child(1) > div > div:nth-child(2) > input").click();
        page.fill("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[2]/div[1]/div[1]/div/div[2]/input","3456");
        page.locator("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[2]/div[2]/div[2]/div/div[2]/div/div/input").click();
        page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[2]/div[2]/div[2]/div/div[2]/div/div[2]/div/div[3]/div[4]/div");
        page.locator("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[2]/div[2]/div[2]/div/div[2]/div/div/input").click();
        page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[2]/div[2]/div[2]/div/div[2]/div/div[2]/div/div[1]/button[2]");
        page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[2]/div[2]/div[2]/div/div[2]/div/div[2]/div/div[3]/div[16]/div");
        page.locator("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[3]/div[1]/div[1]/div/div[2]/div/div[1]/div[1]").click();
        page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[3]/div[1]/div[1]/div/div[2]/div/div[2]/div[2]");
        page.locator("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[3]/div[1]/div[2]/div/div[2]/div/div[1]/div[1]").click();
        page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[3]/div[1]/div[2]/div/div[2]/div/div[2]/div[3]");
        page.locator("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[4]/button").click();

        //Update contact
//          page.locator("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[6]/a").click();
//          page.locator("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[1]/div[2]/div[2]/a").click();
//          page.locator("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > div > div.orangehrm-edit-employee-content > div.orangehrm-horizontal-padding.orangehrm-vertical-padding > form > div:nth-child(6) > div > div:nth-child(1) > div > div:nth-child(2) > input").click();
//          page.fill("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > div > div.orangehrm-edit-employee-content > div.orangehrm-horizontal-padding.orangehrm-vertical-padding > form > div:nth-child(6) > div > div:nth-child(1) > div > div:nth-child(2) > input","6666");
//          page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[4]/button");

        //Update Emergency information
//            page.locator("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > div > div.orangehrm-edit-employee-navigation > div.orangehrm-tabs > div:nth-child(3) > a").click();
//            page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/div/button");
//            page.locator("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[1]/div/div[1]/div/div[2]/input").click();
//            page.fill("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[1]/div/div[1]/div/div[2]/input","mickey");
//            page.locator("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[1]/div/div[2]/div/div[2]/input").click();
//            page.fill("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[1]/div/div[2]/div/div[2]/input","xyz");
//            page.locator("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[2]/div/div[1]/div/div[2]/input").click();
//            page.fill("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[2]/div/div[1]/div/div[2]/input","6565");
//            page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[3]/button[2]");


        //Manage Profile Pic
//            page.locator("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[1]/div[1]/div[2]/div/img").click();
//            page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div/form/div[1]/div/div/div[2]/div/button");

        //View Job & Salary details
//            page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[1]/div[2]/div[6]/a");
//            page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[1]/div[2]/div[7]/a");

        //Update Qualifications
//             page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[1]/div[2]/div[9]/a");
//             page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[2]/div[3]/div/div[2]/div/div/div[7]/div/button[2]");
//             page.fill("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[2]/div[1]/form/div[1]/div/div[1]/div/div[2]/input","mmm");
//             page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[2]/div[1]/form/div[2]/div/div[1]/div/div[2]/div/div/input");
//             page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[2]/div[1]/form/div[2]/div/div[1]/div/div[2]/div/div[2]/div/div[3]/div[15]/div");
//             page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[2]/div[1]/form/div[4]/button[2]");

        //Update Membership
//               page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[1]/div[2]/div[10]/a");
//               page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[5]/div[3]/div/div[2]/div/div/div[8]/div/button[1]");
//               page.fill("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[5]/div/form/div[3]/div/div/div/div[2]/textarea","bcbcbcbc");
//               page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[5]/div/form/div[4]/button[2]");

        //Data Purge
//               page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[5]/div[3]/div/div[2]/div/div/div[8]/div/button[2]");
//               page.click("//*[@id=\"app\"]/div[3]/div/div/div/div[3]/button[2]");


        //Explore & Update Buzz
//        page.click("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[12]/a");
//        page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div/div[2]/button[2]");
//                 page.fill("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div/div[1]/div[1]/div[2]/form/div/textarea","Heyy");
//                 page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div/div[1]/div[1]/div[2]/form/div/div/button");

        //Delete Post
//                 page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div/div[2]/button[1]");
//                 page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div/div[3]/div[11]/div/div[1]/div/div[2]/li/button");
//                 page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div/div[3]/div[11]/div/div[1]/div/div[2]/li/ul/li[1]");
//                 page.click("//*[@id=\"app\"]/div[3]/div/div/div/div[3]/button[2]");

        //`Like and comment functionalities
//        page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div/div[2]/button[1]");
//        page.click("//*[@id=\"heart-svg\"]");
//        page.click("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div/div[3]/div[12]/div/div[3]/div[1]/button[1]");
//        //Commenting on a post but they have not provided specific button for that, so have to use enter key manually.
//        page.fill("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div/div[3]/div[12]/div/div[4]/div/form/div/div[2]/input", "So good");
    }
}
