    package com.expertrise.automation.seleniumTraining;

    import io.github.bonigarcia.wdm.WebDriverManager;
    import org.openqa.selenium.WebDriver;
    import org.openqa.selenium.chrome.ChromeDriver;
    import org.openqa.selenium.edge.EdgeDriver;
    import org.openqa.selenium.firefox.FirefoxDriver;

    public class FirstProgram {

        public  static void main(String[] args) {
            WebDriverManager.chromedriver().setup();
            WebDriver  driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.github.com/");
            System.out.println("Chrome Browser Title : " + driver.getTitle());
            System.out.println("Chrome Browser URL   : " + driver.getCurrentUrl());
    //        driver.quit();

            WebDriverManager.firefoxdriver().setup();
            WebDriver ffDriver = new FirefoxDriver();
            ffDriver.manage().window().maximize();
            ffDriver.get("https://www.github.com/sriram1224");
            System.out.println("FireFox Browser Title"+ ffDriver.getTitle());
            System.out.println("FireFox Browser URL"+ffDriver.getCurrentUrl());

            System.setProperty(
                    "webdriver.edge.driver",
                    "D:\\edgedriver_win64\\msedgedriver.exe"
            );
            WebDriver eDriver = new EdgeDriver();

            eDriver.manage().window().maximize();

            eDriver.get("https://leetcode.com/");

            System.out.println("Edge Browser Title : "
                    + eDriver.getTitle());

            System.out.println("Edge Browser URL : "
                    + eDriver.getCurrentUrl());


            driver.quit();
            ffDriver.quit();
            eDriver.quit();

        }


    }
