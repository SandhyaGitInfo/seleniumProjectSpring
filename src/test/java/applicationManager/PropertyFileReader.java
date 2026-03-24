package applicationManager;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


public class PropertyFileReader {
//	private static Properties properties;

//    public static Properties loadProperties() {
//        if (properties == null) {
//            properties = new Properties();
//            try {
//                FileInputStream fis = new FileInputStream("src/test/resources/local.properties");
//                properties.load(fis);
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//        }
//        return properties;
//    }
//
//    public static String get(String key) {
//        return loadProperties().getProperty(key);
//    }
	
	

	  public static Properties loadProperties() {

	        Properties prop = new Properties();

	        try {

	            FileInputStream fis = new FileInputStream(
	                    System.getProperty("user.dir")
	                    + "/src/test/resources/local.properties");

	            prop.load(fis);

	        } catch (IOException e) {

	            e.printStackTrace();

	        }

	        return prop;
	    }

}


