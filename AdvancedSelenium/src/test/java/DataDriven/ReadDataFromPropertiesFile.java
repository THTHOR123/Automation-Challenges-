package DataDriven;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class ReadDataFromPropertiesFile {

	public static void main(String[] args) throws Exception {
		
		Properties pObj = new Properties();
		
		FileInputStream fis = new FileInputStream("C:\\Users\\User\\OneDrive\\Desktop\\Data\\commonData.properties");
		
		pObj.load(fis);
		
		
//		pObj.getProperty("")
	}
}
