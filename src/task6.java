import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.junit.jupiter.api.Test;

public class task6 {
    public static void main (String[]arges) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.amazon.com/");
        String pageSource = driver.getPageSource();

        if (pageSource.contains("Performance Metrics") || pageSource.contains("Gateway")) {
            System.out.println("Found 'Performance Metrics' or 'Gateway' in source.");
        } else {
            System.out.println("Did NOT find target words in source.");
        }

        driver.quit();
    }
}
