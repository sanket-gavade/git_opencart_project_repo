/*
package utilities;
 
import java.io.IOException;
 
import org.testng.annotations.DataProvider;
 
public class DataProviders {


	// DataProvider 1

	@DataProvider(name="LoginData")

	public String[][] getData() throws IOException

	{

		String path=".\\testData\\Opencart_LoginData.xlsx";    // taking excel file from testdata

		System.out.println("Test Data 1");

		ExcelUtility xlutil=new ExcelUtility(path);    // creating an object for xl utility

		System.out.println("Test Data 2");

		int totalrows=xlutil.getRowCount("Sheet1");

		int totalcols=xlutil.getCellCount("Sheet1", 1);

		System.out.println(totalrows+" "+totalcols);

		String logindata[][]=new String[totalrows][totalcols]; // created for two dimension array

		for(int i=1;i<=totalrows;i++)  // 1 // read the data from xl storing in twoDArray

		{

			System.out.println("Entering in for loop");

			for(int j=0;j<totalcols;j++) //0 i is rows j is col

			{

				logindata[i - 1][j]=xlutil.getCellData("Sheet1", i, j);   //1,0

				System.out.println("Hello...");

			}

		}

		return logindata;    // returning two dimensional array

	}

	// Data Provider 2

	// Data Provider 3

	// Data Provider 4
 
}
*/
 
