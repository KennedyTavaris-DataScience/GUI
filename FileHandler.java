import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class FileHandler 
{
	private String surveyFile = "survey_results.csv";
	private FileWriter fileOutput;
	private PrintWriter printWriter;
	
	
	//writes header to the file 
	FileHandler() 
	{
	try {
		FileWriter fw = new FileWriter("survey_results.csv", true);
		BufferedWriter bw = new BufferedWriter(fw);
		bw.write("\n DateTime,FirstName,LastName,PhoneNumber,Email,Sex,Water,Meals,Wheat,Sugar,Dairy,Miles,Weight");
		bw.write("\n");
		bw.close();
			
			
	
	}catch(IOException e)
		{
		e.printStackTrace();
		}
		
	}
	

	

	/**
	 * 
	 * @param surveyData
	 */

	public void writeResults(String surveyData)
	{
		//writes the data from the survey to the selected file
		FileWriter fw;
		try {
			fw = new FileWriter("survey_results.csv", true);
		BufferedWriter bw = new BufferedWriter(fw);
		bw.append(surveyData);
		bw.close();
	
	
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
	
	
	
	
}


