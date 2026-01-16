package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {

        System.setProperty("webdriver.chrome.driver", "C:/chromedriver.exe");
        WebDriver web = new ChromeDriver();
        web.get("https://praha.educanet.cz/teachers/pedagogicky-sbor/");
        List<WebElement> l1 = web.findElements(By.cssSelector(".post-box-title-inner"));
        List<WebElement> l2 = web.findElements(By.cssSelector(".contact-mail"));
        int i = 0;
        while (i < 76) {

            PrintWriter pw = new PrintWriter("ListUcitelu.list");

            String t1 = l1.get(i).getText();
            String t2 = l2.get(i).getText();
            System.out.println(t1);

            pw.println(t1 + " " + t2);

            i++;
        }
    }
}