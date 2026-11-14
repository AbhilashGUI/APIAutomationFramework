package Utils;

import com.codoid.products.exception.FilloException;
import com.codoid.products.fillo.Connection;
import com.codoid.products.fillo.Fillo;
import com.codoid.products.fillo.Recordset;

public class FilloUtil {

    public static String filepath=System.getProperty("user.dir")+ "/src/main/java/Resources/TD.xlsx";

    public static String fetchdatafromxlsx(String Sheetname,String id,String fieldname) throws FilloException {
      String value=null;
      Fillo fillo=new Fillo();
      Connection connection=fillo.getConnection(filepath);
      String query= "Select * from " + Sheetname + " " + "where ID='"+ id + "'";
      Recordset recordset=connection.executeQuery(query);
      while (recordset.next())
      {
          value= recordset.getField(fieldname);
      }

      recordset.close();
      connection.close();
      return value;
    }

}

