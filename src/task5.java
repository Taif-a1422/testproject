import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.junit.jupiter.api.Test;


public class task5 {

    public static void main (String[]arges) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        String expectedUrl = "https://www.facebook.com/";
        driver.get(expectedUrl);

        String actualUrl = driver.getCurrentUrl();
        String title = driver.getTitle();

        System.out.println("Actual URL: " + actualUrl);
        System.out.println("Title: " + title);

        if (expectedUrl.equals(actualUrl)) {
            System.out.println("URL Matched");
        } else {
            System.out.println("URL Not Matched");
        }

        if (title.toLowerCase().contains("facebook")) {
            System.out.println("Title contains 'Facebook'");
        } else {
            System.out.println("Title does NOT contain 'Facebook'");
        }

        driver.quit();
    }
}