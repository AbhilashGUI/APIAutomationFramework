package Endpoints;

import Utils.FilloUtil;
import Utils.PropertyReaderUtil;
import com.codoid.products.exception.FilloException;


public class APIConstants {

    //Central confirguration

    public static final String BASE_URL;
    public static String CREATE_BOOKING;
    public static String UPDATE_BOOKING;

    static {

        try {
            BASE_URL=FilloUtil.fetchdatafromxlsx("Sheet1","BaseUrl","value");
            CREATE_BOOKING=PropertyReaderUtil.readkey("CREATE_BOOKING");
            UPDATE_BOOKING=PropertyReaderUtil.readkey("UPDATE_BOOKING");
        } catch (Exception e) {
            throw new RuntimeException("Failed to load API Configuration",e);


        }

    }





}