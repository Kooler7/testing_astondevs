package com.testing_astondevs;


import java.time.Duration;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput;




public class Main {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        int waitingTime = 3;


        // Открытие необходимой страницы браузера
        String adress = "https://astondevs.ru/";
        driver.manage().window().maximize();
        driver.get(adress);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(waitingTime));

        //Открытие вкладки Какрьера
        WebElement careerElement = driver.findElement(By.xpath("//p[contains(text(),'Карьера')]"));
        Actions actions = new Actions(driver);
        actions.moveToElement(careerElement).perform();
        careerElement.click();


        //Нажатие на ссылку Курсы
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(waitingTime * 3));
        WebElement courcesLinkElement = driver.findElement(By.xpath("//a[@href='https://career.astondevs.ru/courses']"));
        courcesLinkElement.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(waitingTime));


        //Нажатие на ссылку QA Engineer Java
        Object[] windowHandles = driver.getWindowHandles().toArray();
        driver.switchTo().window((String) windowHandles[1]);
        WheelInput.ScrollOrigin scrollOrigin = WheelInput.ScrollOrigin.fromViewport();
        double windowHeight = driver.manage().window().getSize().getHeight();
        double target = windowHeight * 2;
        Actions scroll = new Actions(driver);
        scroll.scrollFromOrigin(scrollOrigin, 0, (int) target).build().perform();
        WebElement qajavaElement = driver.findElement(By.xpath("//h3[contains(text(),'Курс «QA Engineer Java»')]"));
        qajavaElement.click();

        //Нажатие на кнопку Отправить
        windowHandles = driver.getWindowHandles().toArray();
        driver.switchTo().window((String) windowHandles[2]);
        WebElement button = driver.findElement(By.xpath("//button[contains(text(),'Оставить заявку')]"));
        button.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(waitingTime));

        //Заполнение формы
        WebElement fullName = driver.findElement(By.id("fullName"));
        scrollOrigin = WheelInput.ScrollOrigin.fromElement(fullName);
        scroll.scrollFromOrigin(scrollOrigin, 0, (int) target).build().perform();
        fullName.sendKeys("Кулаков Олег");

        WebElement birthDate = driver.findElement(By.name("birthdate"));
        birthDate.click();
        birthDate.sendKeys("27");
        birthDate.sendKeys("02");
        birthDate.sendKeys("1982");


        WebElement city = driver.findElement(By.id("city"));
        city.sendKeys("Мурманск");

        WebElement phone = driver.findElement(By.name("phone"));
        phone.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(waitingTime));
        phone.sendKeys("9522978385");


        WebElement email = driver.findElement(By.name("email"));
        email.sendKeys("holgcool@bk.ru");

        WebElement telegram = driver.findElement(By.id("telegram"));
        telegram.sendKeys("@Oleg_Electron");

        target = windowHeight * 0.8;
        scroll.scrollFromOrigin(scrollOrigin, 0, (int) target).build().perform();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(waitingTime));
        
        WebElement education = driver.findElement(By.name("education"));
        education.click();
        education.clear();
        education.sendKeys("НОУ ВО 'Московский технологический институт', факультет техники и технологии, форма - заочная, электроэнергетика, высшее, 2010 - 2014 года обучения. ");
        education.sendKeys("'ММРК им. И. И. Месяцева', факультет электромеханический, форма - заочная, эксплуатация транспортного электрооборудования и средств автоматики (на водном транспорте), среднее-специальное, 2005 - 2009 года обучения.");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(waitingTime));

        WebElement additionalEducation = driver.findElement(By.name("additionalEducation"));
        additionalEducation.click();
        additionalEducation.clear();
        additionalEducation.sendKeys("ФГАОУ УВО 'Национальный исследовательский Томский государственный университет', тестировщик программного обеспечения, повышение квалификации, 2022 год обучения. ");
        additionalEducation.sendKeys("Видеоуроки на Youtube.");

        WebElement radioNo = driver.findElement(By.xpath("//input[@value='Нет']/following-sibling::span[1]"));
        radioNo.click();

        WebElement radioYes = driver.findElement(By.xpath("//input[@value='Да, готов (-а)']/following-sibling::span[1]"));
        radioYes.click();

        target = windowHeight * 0.8;
        scroll.scrollFromOrigin(scrollOrigin, 0, (int) target).build().perform();

        WebElement courseButton = driver.findElement(By.id("menu-button-:R2kpminamkqjttriusqH1:"));
        courseButton.click();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(waitingTime));
        WebElement headHunter = driver.findElement(By.xpath("//button[@data-index='4']"));
        headHunter.click();

        WebElement submit = driver.findElement(By.xpath("//button[contains(text(),'Отправить заявку')]"));
        submit.click();




        
        
    }
}