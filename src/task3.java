import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.junit.jupiter.api.Test;


public class task3 {

    public static void main (String[]arges) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.amazon.com/");

        System.out.println("Original Position: " + driver.manage().window().getPosition());
        System.out.println("Original Size: " + driver.manage().window().getSize());

        driver.manage().window().setPosition(new Point(100, 100));
        driver.manage().window().setSize(new Dimension(1024, 768));

        Thread.sleep(2000);

        System.out.println("New Position: " + driver.manage().window().getPosition());
        System.out.println("New Size: " + driver.manage().window().getSize());

        driver.quit();
    }
}


