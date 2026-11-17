package Hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.restassured.RestAssured;

public class hooks4 {

@Before
    public void beforescenario()
{
    System.out.println("Staring API Test Scenario");
    RestAssured.reset();
}

@After
    public void afterscenario()
{
    System.out.println("Completed API Test Scenario");
    RestAssured.reset();
}
}
