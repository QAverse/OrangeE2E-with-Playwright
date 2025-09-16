package Login;
import com.microsoft.playwright.*;
import java.nio.file.Paths;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//LOGIN MODULE
public class LoginPage {
    public static void main(String[] args) {
        Playwright P = Playwright.create();
        Browser B = P.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext B2 = B.newContext(new Browser.NewContextOptions().setRecordVideoDir(Paths.get("/Videos")));
        Page ob = B2.newPage();
        ob.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        String currentUrl = ob.url();
        System.out.println("currentURL : " + currentUrl);

        //Title Printing
        String Title = ob.title();
        System.out.println("Title : " + Title);

        //Entering valid Username & Password
        ob.getByPlaceholder("Username").fill("Admin");
        ob.waitForTimeout(1000);
        ob.getByPlaceholder("Password").fill("admin123");
        ob.waitForTimeout(1000);
        ob.click("#app > div.orangehrm-login-layout > div > div.orangehrm-login-container > div > div.orangehrm-login-slot > div.orangehrm-login-form > form > div.oxd-form-actions.orangehrm-login-action > button");
//        if (ob.url().equals("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index)) {
//            System.out.println("Login Successfully");
//        } else {
//            System.out.println("login failed");
//        }
//
//               ob.waitForTimeout(3000);
//               ob.goBack();

        //Entering invalid Username and valid Password
//        ob.getByPlaceholder("Username").fill( "addd");  //while testing its getting login even with the wrong username but in actual its not getting login.
//        ob.waitForTimeout(1000);
//        ob.getByPlaceholder("Password").fill("admin123");
//        ob.waitForTimeout(1000);
//        ob.click("#app > div.orangehrm-login-layout > div > div.orangehrm-login-container > div > div.orangehrm-login-slot > div.orangehrm-login-form > form > div.oxd-form-actions.orangehrm-login-action > button");
//        if (ob.url().contains("dashboard")) {
//            System.out.println("Login Successfully");
//        } else {
//            System.out.println("invalid Username");
//        }

        //Entering valid Username & invalid Password
//        ob.getByPlaceholder("Username").fill("Admin");
//        ob.waitForTimeout(1000);
//        ob.getByPlaceholder("Password").fill("adddd");
//        ob.waitForTimeout(1000);
//        ob.click("#app > div.orangehrm-login-layout > div > div.orangehrm-login-container > div > div.orangehrm-login-slot > div.orangehrm-login-form > form > div.oxd-form-actions.orangehrm-login-action > button");
//          if (ob.url().contains("dashboard")) {
//            System.out.println("Login Successfully");
//        } else {
//            System.out.println("invalid Password");
//        }

        //Entering invalid Username & Password
//          ob.getByPlaceholder("Username").fill("abc");
//          ob.waitForTimeout(1000);
//          ob.getByPlaceholder("Password").fill("bbb");
//          ob.waitForTimeout(1000);
//          ob.click("#app > div.orangehrm-login-layout > div > div.orangehrm-login-container > div > div.orangehrm-login-slot > div.orangehrm-login-form > form > div.oxd-form-actions.orangehrm-login-action > button");
//          if (ob.url().contains("dashboard")) {
//            System.out.println("Login Successfully");
//        } else {
//            System.out.println("invalid Credentials");
//        }

        //Leaving Username blank
//        ob.getByPlaceholder("Username").fill("");
//        ob.waitForTimeout(1000);
//        ob.getByPlaceholder("Password").fill("bbb");
//        ob.waitForTimeout(1000);
//        ob.click("#app > div.orangehrm-login-layout > div > div.orangehrm-login-container > div > div.orangehrm-login-slot > div.orangehrm-login-form > form > div.oxd-form-actions.orangehrm-login-action > button");
//        if (ob.url().contains("dashboard")) {
//            System.out.println("Login Successfully");
//        } else {
//            System.out.println("Username is Required");
//        }

        //Leaving Password blank
//        ob.getByPlaceholder("Username").fill("Admin");
//        ob.waitForTimeout(1000);
//        ob.getByPlaceholder("Password").fill("");
//        ob.waitForTimeout(1000);
//        ob.click("#app > div.orangehrm-login-layout > div > div.orangehrm-login-container > div > div.orangehrm-login-slot > div.orangehrm-login-form > form > div.oxd-form-actions.orangehrm-login-action > button");
//        if (ob.url().contains("dashboard")) {
//            System.out.println("Login Successfully");
//        } else {
//            System.out.println("Password is Required");
//        }


        //Leaving Username & Password blank
//        ob.getByPlaceholder("Username").fill("");
//        ob.waitForTimeout(1000);
//        ob.getByPlaceholder("Password").fill("");
//        ob.waitForTimeout(1000);
//        ob.click("#app > div.orangehrm-login-layout > div > div.orangehrm-login-container > div > div.orangehrm-login-slot > div.orangehrm-login-form > form > div.oxd-form-actions.orangehrm-login-action > button");
//        if (ob.url().contains("dashboard")) {
//            System.out.println("Login Successfully");
//        } else {
//            System.out.println("Username & Password is Required");
//        }



        //Verifying that the forget password function is working while click on it.
//        ob.click("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[4]/p");
//        ob.getByPlaceholder("username").fill("Admin");
//        ob.click("button[type=\"submit\"]");
//        if(ob.url().contains("Reset Password")){
//            System.out.println("Reset Password is not working");
//        }
//        else{
//            System.out.println("Reset Password is working");
//        }
//        Admin A = new Admin(ob);
//        A.Run();
        MyInfo M = new MyInfo(ob);
        M.Start();



    }
}


