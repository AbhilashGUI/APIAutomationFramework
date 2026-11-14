package Actions;

import io.restassured.response.Response;
import org.testng.Assert;

import static org.testng.Assert.assertEquals;

public class AssertActions {

    //This is an important Java concept called method overloading.
    //Java decides which implementation to use.
    //This is compile-time polymorphism.


 public void Verifystatuscode(Response response) {
     assertEquals(String.valueOf(response.getStatusCode()).startsWith("200"), true,
             "value of the status code is " + response.getStatusCode());

 }
public  void Verifyresponsebody(String actual, String expected, String description)
{
    assertEquals(actual,expected,description);

    }
    public  void Verifyresponsebody(float actual, float expected, float description)
    {
        assertEquals(actual,expected,description);

    }

    public  void Verifyresponsebody(int actual, int expected, int description)
    {
        assertEquals(actual,expected,description);

    }

    public  void Verifyresponsebody(double actual, double expected, double description)
    {
        assertEquals(actual,expected,description);

    }

    public  void Verifyresponsebody(boolean actual, boolean expected, String description)
    {
        assertEquals(actual, expected, description);

    }



}



