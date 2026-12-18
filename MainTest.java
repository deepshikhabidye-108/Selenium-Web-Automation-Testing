import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

class MainTest {

    WebDriver driver;

    @BeforeClass
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    // CASE 1 - TEXT
    @Test(priority = 1)
    public void textTest() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/");
        String text = driver.findElement(By.tagName("h1")).getText();
        System.out.println("Text: " + text);
        Assert.assertTrue(text.contains("Welcome"));
        
        Thread.sleep(2500);
    }

    // CASE 2 - BUTTON
    @Test(priority = 2)
    public void buttonTest() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
        WebElement button = driver.findElement(
            By.xpath("//button[text()='Add Element']"));
        Assert.assertTrue(button.isDisplayed());
        Thread.sleep(2500);
    }

    // CASE 3 - CHECKBOX
    @Test(priority = 3)
    public void checkboxTest() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/checkboxes");
        WebElement checkbox = driver.findElement(
            By.xpath("(//input[@type='checkbox'])[1]"));
        checkbox.click();
        Assert.assertTrue(checkbox.isSelected());
        Thread.sleep(2500);
    }

    // CASE 4 - CLICK
    @Test(priority = 4)
    public void clickTest() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
        driver.findElement(By.xpath("//button[text()='Add Element']")).click();
        Assert.assertTrue(driver.findElement(
            By.className("added-manually")).isDisplayed());
        Thread.sleep(2500);
    }

    // CASE 5 - KEYS
    @Test(priority = 5)
    public void keysTest() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/key_presses");
        driver.findElement(By.id("target")).sendKeys("A");
        String result = driver.findElement(By.id("result")).getText();
        System.out.println("Keys: " + result);
        Assert.assertTrue(result.contains("A"));
        Thread.sleep(2500);
    }

    // CASE 6 - NAVIGATION
    @Test(priority = 6)
    public void navigationTest() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/");
        driver.navigate().to(
            "https://the-internet.herokuapp.com/checkboxes");
        driver.navigate().back();
        driver.navigate().forward();
        driver.navigate().refresh();
        Assert.assertTrue(driver.getCurrentUrl().contains("checkboxes"));
        Thread.sleep(2500);
    }

    // CASE 7 - MANAGE
    @Test(priority = 7)
    public void manageTest() throws InterruptedException {
        driver.manage().window().maximize();
        Assert.assertTrue(driver.manage().window().getSize().getWidth() > 0);
        System.out.println("Browser window maximized");
        Thread.sleep(2500);
    }

    // CASE 8 - WINDOWS
    @Test(priority = 8)
    public void windowsTest() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/windows");

        String mainWindow = driver.getWindowHandle();

        driver.findElement(By.linkText("Click Here")).click();

        for (String window : driver.getWindowHandles()) {
            if (!window.equals(mainWindow)) {
                driver.switchTo().window(window);
                System.out.println("New Window: " + driver.getTitle());
                driver.close();
                Thread.sleep(2500);
            }
        }

        driver.switchTo().window(mainWindow);
    }

    @AfterClass
    public void closeBrowser() {
        driver.quit();
    }
}