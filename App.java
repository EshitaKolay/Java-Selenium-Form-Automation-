package comDemoForm;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	
    	  //webbrowser
    	  WebDriver wc= new ChromeDriver();
    	  
    	  //copy the link of the html file in live server
          wc.get("http://127.0.0.1:5500/Register.html");
          
          //display title
          System.out.println("Title is:"+wc.getTitle());
          
          
    	  wc.findElement(By.id("name")).sendKeys("ABC");
    	  System.out.println("Entered name");
    	  
    	  wc.findElement(By.id("email")).sendKeys("ABC@gmail.com");
    	  System.out.println("Entered gmail");
    	  
    	  wc.findElement(By.id("pass")).sendKeys("12345abc");
    	  System.out.println("Entered pass");
    	  
    	  wc.findElement(By.cssSelector("#sub-btn")).click();
    	  System.out.println("Done!");
    }
}
