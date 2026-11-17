package Hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.restassured.RestAssured;

public class hooks3 {


    @Before
    public void beforescenario()
    {
        System.out.println("Starting  API test Scenario");
        RestAssured.reset();
    }

    @After
    public void afeterscenario()
    {
        System.out.println("Completed API test Scenario");
        RestAssured.reset();

    }
}
