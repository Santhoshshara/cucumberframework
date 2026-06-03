package com.Base_Class;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base_Class {
	public static WebDriver driver;

	public static WebDriver browserLaunch() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		return driver;
	}

	public static void maximize() {
		driver.manage().window().maximize();
	}

	public static void quit() {
		driver.quit();
	}

	// navigate back

	public static void back() {
		driver.navigate().back();
	}

	// click
	public static void click(WebElement element) {
		element.click();
	}

	// Send Keys
	public static void sendKey(WebElement element, String value) {
		element.clear();
		element.sendKeys(value);
	}

	// isDisplayed
	public static void isDisplayed(WebElement element) {
		element.isDisplayed();
	}

	// singleSelectDropdown
	public static void singleSelectDropdown(WebElement element, String option) {
		Select Select = new Select(element);
		Select.selectByVisibleText(option);
	}

	// scroll
	public static void scroll(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView();", element);

	}

	// Mouse Move
	public static void moveToElement(WebElement element) {
		Actions action = new Actions(driver);
		action.moveToElement(element).perform();

	}

	// Explicitly Wait
	public static WebElement visibilityOfElementLocated(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		return wait.until(ExpectedConditions.visibilityOf(element));
	}

	// screenshot
	public static String takeScreenshot(String bugName) {
		String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

		String path = System.getProperty("user.dir") + "/Screenshots/" + bugName + "_" + timeStamp + ".png";

		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File dest = new File(path);

		try {
			FileUtils.copyFile(src, dest);
		} catch (IOException e) {
			e.printStackTrace();
		}

		return path;
	}

	////////////////////////////////////////////////////////////////////////////////////////////////////

	// product count box
	public static void countBox(WebElement element) {
		String qtyValue = element.getAttribute("value").trim();
		int quantity = Integer.parseInt(qtyValue); // convert string to int
		if (quantity > 0) {
			WebElement removeCheckbox = driver.findElement(By.xpath("//input[@name='removefromcart']"));
			removeCheckbox.click();
		}
	}

}
