package Utilities;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigRead {

    static Properties props = new Properties();

    static {
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/configfile.properties");
            props.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {
        return props.getProperty(key);
    }
}

//    public void readconfigurations() throws IOException {
//        FileReader FR = new FileReader(System.getProperty("user.dir")+"\\src\\test\\resources\\ConfigFiles\\Config.properties");
//        Properties PR = new Properties();
//        PR.load(FR);
//        System.out.println(PR.getProperty("Browser"));
//        System.out.println(PR.getProperty("user"));
//        System.out.println(PR.getProperty("password"));
//        System.out.println(PR.getProperty(System.getProperty("user.dir")));
//
//    }

