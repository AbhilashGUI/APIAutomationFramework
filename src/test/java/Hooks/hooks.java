package Hooks;


import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.restassured.RestAssured;

    public class hooks {

        @Before
        public void beforeScenario() {

            System.out.println("Starting API Test Scenario");

            RestAssured.reset();
        }

        @After
        public void afterScenario() {

            System.out.println("Completed API Test Scenario");

            RestAssured.reset();
        }
    }


