package hooks;

import base.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    @Before
    public void setUp() {
        System.out.println("Setup: Launching browser");
        DriverManager.setDriver();
    }

    @After
    public void tearDown() {
        System.out.println("Teardown: Closing browser");
        DriverManager.quitDriver();
    }
}
