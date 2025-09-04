import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class task1 {
    public static void main(String[]arges){
        WebDriver driver=new ChromeDriver();
        driver.get("Https://clarusway.com/");
        driver.get("Http://amazon.com/");
        driver.navigate().back();
        driver.navigate().forward();
        driver.navigate().refresh();
        driver.quit();

    }
}
