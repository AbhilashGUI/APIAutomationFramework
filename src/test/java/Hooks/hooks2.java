package Hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.restassured.RestAssured;

public class hooks2 {

    @Before
    public void beforescenario()
    {
        System.out.println("Starting API test scenario");

        RestAssured.reset();
    }

    @After
    public void afterscenario()
    {
        System.out.println("Completed API test scenario");
        {
            RestAssured.reset();
        }
    }
}
