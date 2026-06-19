package readDataFromPropertiseFile;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class EG1 {
    static void main(String[] args) throws IOException {
        // locate file using FileInputStream
        FileInputStream myFile = new FileInputStream("C:\\Users\\sarik\\OneDrive\\Desktop\\Sarika Practice Java\\SeleniumTool\\application.propertise");
        //create an object of Properties class
        Properties properties = new Properties();
        //load file using properties object
        properties.load(myFile);
        //read data
        String applicationUrl = properties.getProperty("url");
        System.out.println("applicationUrl is "+applicationUrl);

        String applicationPWD = properties.getProperty("pwd");
        System.out.println("application PWD is "+applicationPWD);

        String applicationUN = properties.getProperty("un");
        System.out.println("application UN is "+applicationUN );




    }
}
