package Helper_Package;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Configiration_reder {
    public static Properties p;

    public Configiration_reder() throws IOException {

        File config = new File(
                "C:\\Users\\hp\\eclipse-workspace\\Democucumber\\src\\test\\java\\Dot_Properties\\Data_Property.Properties");

        FileInputStream fis = new FileInputStream(config);

        p = new Properties();
        p.load(fis);
    }

    public String Base_url() {
        return p.getProperty("Application_Url");
    }

    
}
