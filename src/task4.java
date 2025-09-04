import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.junit.jupiter.api.Test;

public class task4 {

    public static void main (String[]arges) throws InterruptedException {
        WebDriver driver = new FirefoxDriver();

        driver.get("https://www.youtube.com/");
        String title = driver.getTitle();

        if (title.toLowerCase().contains("video")) {
            System.out.println("Title contains 'video'");
        } else {
            System.out.println("Title does NOT contain 'video'");
        }

        driver.quit();
    }
}

