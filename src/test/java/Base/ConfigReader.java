package Base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


public class ConfigReader {
    private  static Properties properties;
    public static FileInputStream fis;

    public static void loadProperties() throws IOException {
        properties=new Properties();
        try {
            fis = new FileInputStream("src/test/java/resources/config.properties");
        }
        catch(IOException e){
            throw new RuntimeException("cannot load properties file");

        }
        properties.load(fis);
        fis.close();

    }

    public static String getValue(String key){
        return properties.getProperty(key);
    }


}