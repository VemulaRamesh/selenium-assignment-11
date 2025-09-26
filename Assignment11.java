package assigments;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Assignment11 {
	
	public static void main(String[] args) throws IOException {
		
		FileInputStream fis=new FileInputStream("Properties\\config1.properties");
		Properties pr=new Properties();
		pr.load(fis);
		
	    WebDriver driver;
	    
		switch(pr.getProperty("browser").toLowerCase()) {
		
		case "chrome": 
			driver=new ChromeDriver();
			driver.get(pr.getProperty("url"));
			break;
			
		case "firefox":
			driver=new FirefoxDriver();
			driver.get(pr.getProperty("url"));
			break;
			
		case "edge":
			driver=new EdgeDriver();
			driver.get(pr.getProperty("url"));
			break;
			
		default:
			System.out.println("please choose chrome/firefox/edge browser");
	
		}
		
	}
	

}
