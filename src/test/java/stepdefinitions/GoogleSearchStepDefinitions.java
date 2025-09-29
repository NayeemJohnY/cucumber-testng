package stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.DriverManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GoogleSearchStepDefinitions {

    WebDriver driver;

    @Given("I open the Chrome browser")
    public void i_open_the_chrome_browser() {
        driver = DriverManager.getDriver();
    }

    @Given("I navigate to {string}")
    public void i_navigate_to(String string) {
        driver.get(string);
    }

    @When("I enter {string} in the search box")
    public void i_enter_in_the_search_box(String string) {
        driver.findElement(By.name("q")).sendKeys(string);
    }

    @When("I submit the search")
    public void i_submit_the_search() {
        driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
        WebElement shadowRoot = (WebElement) driver.findElement(By.name("q")).getShadowRoot();
    }

    @Then("the page title should contain {string}")
    public void the_page_title_should_contain(String string) {
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(ExpectedConditions.titleContains(string));
        Assert.assertTrue(driver.getTitle().contains(string));
    }

    
}
