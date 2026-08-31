import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.lang.NumberFormatException;

public class WeatherAnalyzer {
	public static void main(String [] args){

		String [][] rawFileData = readCVS(args[0]);
		int fileIndexSize = rawFileData.length;

		double[] values = extractNumericColumn(rawFileData, fileIndexSize);

		String columnName = rawFileData[0][0]+rawFileData[0][1]+rawFileData[0][2]+rawFileData[0][3]+rawFileData[0][4]+rawFileData[0][5];

		displayStatistics(values, columnName);


	}

	public static double[] extractNumericColumn(String[][] data, int columnIndex){
		//Initiliser
		double[] doubleValueArray = new double[5];
		int indexGuard = 0;
		

		for(int i = 1; i < data.length; i++){

			if(data[i][0] != null){ //Check if it is empty, lousy

			try{
				indexGuard = 0;

				for(int j = 1; j < 6; j++){
					doubleValueArray[j-1] += Double.parseDouble(data[i][j]);
					indexGuard += 1;
				}

			}catch(Exception e){
				System.out.println("Error! Miss data Detected!");
				System.out.println("Removing Data");
				System.out.println("............");

				for(int k = indexGuard; k > 0; k--){
					doubleValueArray[k] = doubleValueArray[k] - Double.parseDouble(data[i][k+1]);

				}

				System.out.println("Fixing Complete");

			}		 



			}

		}


		return doubleValueArray;
	}

	public static void displayStatistics(double[] values, String columnName){

	}

	public static String[][] readCVS(String fileName){
		//Read File into 2D arrays of Strings {{Rows},Collums{},{}}

		//Initilizer
		//temp 100 box of arrays
		String[][] array = new String[50][6];
		int index = 0;


		try{

		FileInputStream CVSStream = new FileInputStream(fileName);
		Scanner inFS = new Scanner(CVSStream);

		//inFS.nextLine();
		//Clear Header

		while(inFS.hasNext()){


			try{

			String[] row = inFS.nextLine().split(",");

			array[index] = row;
			index += 1;

			}catch(InputMismatchException e){
				System.out.println("Error! Wrong data type.");

			}
		}


		}catch(FileNotFoundException e){
			System.out.println("Error! File Not Found.");

		}


		return array;
	}

}

