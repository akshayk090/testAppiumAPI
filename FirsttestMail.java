import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import kong.unirest.core.HttpRequest;
import kong.unirest.core.HttpResponse;
import kong.unirest.core.JsonNode;
import kong.unirest.core.Unirest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.*;


public class FirsttestMail {
    String apiKey ="aha-sk-0Kw2PhWDpy3YMNF4uotkO-6bK6z8PswbkhyBcb0ga40an6T1WJFrA0wmgTUJazvk";

    AndroidDriver driver;
    @BeforeTest
    public void setUpDriver() throws MalformedURLException {
        String appiumurl ="http://127.0.0.1:4723";
        UiAutomator2Options opt = new UiAutomator2Options();
        opt.setCapability("platformName","Android");
        opt.setCapability("automationname","uiautomator2");
//        opt.setCapability("appPackage","com.android.chrome");
//        opt.setCapability("appActivity","com.google.android.apps.chrome.Main");
        //com.google.android.apps.chrome.Main
        //opt.setCapability();
        opt.setCapability("appium:app","C:\\Users\\aksha\\Downloads\\mydownloads\\TestAppium\\apps\\tempmail.apk");

        URL url =new URL (appiumurl);
        driver =new AndroidDriver(url,opt);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test
    public void TestMailApp() throws Exception{
        WebDriverWait w =new WebDriverWait(driver,Duration.ofSeconds(20));
        WebElement popuow=w.until(ExpectedConditions.elementToBeClickable(By.id("com.android.permissioncontroller:id/permission_allow_button")));
        driver.findElement(AppiumBy.id("com.android.permissioncontroller:id/permission_allow_button")).click();

        //driver.findElement(AppiumBy.id("com.tempmail:id/ivDotFour")).click();
       driver.findElement(AppiumBy.id("com.tempmail:id/ivSkip")).click();
        driver.findElement(AppiumBy.id("com.tempmail:id/ivSkip")).click();
        driver.findElement(AppiumBy.id("com.tempmail:id/ivSkip")).click();
        //driver.findElement(AppiumBy.id("com.tempmail:id/ivSkip")).click();
        driver.findElement(AppiumBy.id("com.tempmail:id/tvCancel")).click();
        //WebDriverWait w =new WebDriverWait()

//        WebElement tempEmailText = w.until(ExpectedConditions.visibilityOfElementLocated(
//                By.id("com.tempmail:id/tvEmail")
//        ));
        WebElement tempEmailText=w.until(ExpectedConditions.elementToBeClickable(By.id("com.tempmail:id/tvEmail")));
       // String tempEmailText = driver.findElement(AppiumBy.id("com.tempmail:id/tvEmail")).getText();
        String capturedemail =tempEmailText.getText();
        System.out.println("Captured Email :"+capturedemail);

        Map<String, Object> fromMap =new HashMap<>();
        fromMap.put("name","My awesome startup");
        fromMap.put("email","info@example.com");

        Map<String, Object> recipMap =new HashMap<>();
        recipMap.put("name","Someone");
        recipMap.put("email",capturedemail);
        List<Map<String,Object>> recipientsMap = Collections.singletonList(recipMap);

        Map<String,Object> contentMap = new HashMap<>();
        contentMap.put("subject","Automation Test Mail Subject");
        contentMap.put("text_body","This Plain text body");
        contentMap.put("html_body","<p> this is HTML body<p>");

        Map<String,Object> payloadMap = new HashMap<>();
        payloadMap.put("from",fromMap);
        payloadMap.put("recipients",recipientsMap);
        payloadMap.put("content",contentMap);



//        Map<String,Object> bodyemail = new HashMap<>();
//        bodyemail.put("from","info@example.com");
//        bodyemail.put("to", Arrays.asList((capturedemail)));
//        bodyemail.put("subject", "Automation Test Mail (Unirest + Map)");
//        bodyemail.put("html", "<p>This is mail sent using Unirest + Map body</p>");

        HttpResponse<JsonNode> response =Unirest.post("https://api.ahasend.com/v1/email")
                .header("Content-Type", "application/json")
                .header("X-API-KEY", apiKey)
                .body(payloadMap)
                .asJson();

        System.out.println("API Response Code: " + response.getStatus());
        System.out.println("API Response Body: " + response.getBody().toPrettyString());

        Assert.assertEquals(response.getStatus(), 200, "Email API failed!");

        Thread.sleep(15000);




    }

    @AfterTest
    public void closeTest(){
       // driver.quit();
    }
}



