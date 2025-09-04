import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.junit.jupiter.api.Test;
public class task2 {

    public static void main(String[]arges) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com/");
        driver.manage().window().maximize();

        // Print position and size
        System.out.println("Position: " + driver.manage().window().getPosition());
        System.out.println("Size: " + driver.manage().window().getSize());

        driver.manage().window().minimize();
        Thread.sleep(5000);

        driver.manage().window().maximize();
        System.out.println("After maximize - Position: " + driver.manage().window().getPosition());
        System.out.println("After maximize - Size: " + driver.manage().window().getSize());

        driver.manage().window().fullscreen();

        driver.quit();
    }

}



