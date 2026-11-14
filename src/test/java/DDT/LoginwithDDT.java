package DDT;

import Utils.UtilExcel;
import org.testng.annotations.Test;

public class LoginwithDDT {

    @Test(dataProvider = "getdata",dataProviderClass = UtilExcel.class)
    public void testlogins(String Username, String Password)
    {
        System.out.println("Username "+Username);
        System.out.println("Password "+Password);
    }

        // Rest Assured code
        //From util class reading the excel file

    }

