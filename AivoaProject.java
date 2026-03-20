package project;

import org.openqa.selenium.By;

import org.openqa.selenium.chrome.ChromeDriver;

public class AivoaProject {

	public static void main(String[] args)  throws InterruptedException {

	        // Launch browser
	        ChromeDriver driver = new ChromeDriver();

	        // Open URL
	        driver.get("http://216.48.184.249:5289/login");

	        // Login
	        driver.findElement(By.id("email")).sendKeys("testing@aivoa.net");
	        driver.findElement(By.id("password")).sendKeys("password123");
	        driver.findElement(By.xpath("//button[@type='submit']")).click();

	        Thread.sleep(3000);

	        // Navigate to Deviation page
	        driver.get("http://216.48.184.249:5289/quality/records/new");

	        // Fill form
	        driver.findElement(By.name("title")).sendKeys("Deviation Test");
	        driver.findElement(By.name("description")).sendKeys("Automation test");

	        // Submit
	        driver.findElement(By.xpath("//button[text()='Submit']")).click();

	        System.out.println("Form submitted");

	        driver.quit();
	    }
	

	}


