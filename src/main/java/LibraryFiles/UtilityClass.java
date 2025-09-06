package LibraryFiles;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class UtilityClass
{
    public static String getPFData(String key) throws IOException, FileNotFoundException {

        FileInputStream file = new FileInputStream("C:\\Users\\Rohit\\Downloads\\CucumberBDD_FI\\src\\main\\java\\LibraryFiles\\PropertyFile.properties");
        Properties p=new Properties();
        p.load(file);
        String value = p.getProperty(key);
        return value;
    }

}
