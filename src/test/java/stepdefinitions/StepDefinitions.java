package stepdefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;

public class StepDefinitions {
    private int num1;
    private int num2;
    private int result;
    

    @Given("I have two numbers {int} and {int}")
    public void i_have_two_numbers_and(Integer int1, Integer int2) {
        num1 = int1;
        num2 = int2;
    }

    @When("I add them")
    public void i_add_them() {
        result = num1 + num2;
    }

    @Then("the result should be {int}")
    public void the_result_should_be(Integer expected) {
        Assert.assertEquals(result, expected.intValue());
    }
}