package commonMethods;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

public class GetData {

    public static ArrayList<String> getExcelData(String testSheetName, String testCaseName) throws IOException {

        ArrayList<String> arrayList = new ArrayList<>();

        // Step1 - Locate the Excel file by creating object of FileInputStream
        FileInputStream fis = new FileInputStream("C:\\Users\\HP\\Desktop\\RestAssured_2023\\RestAssuredTestData\\TestData.xlsx");

        // Step2 - Create the XSSFWorkbook to open the Excel file
        XSSFWorkbook workbook = new XSSFWorkbook(fis);

        // Step3 - Access the desired sheet in Excel
        // Step3.1 Fetch the count of sheets available in Excel file

        int countOfSheet = workbook.getNumberOfSheets();

        // Step3.2 Fetch the name of sheet and compare against desired sheet name
        for (int i=0;i<countOfSheet;i++)
        {
            String getSheetName = workbook.getSheetName(i);
            if(getSheetName.equalsIgnoreCase(testSheetName))
            {
//                System.out.println(getSheetName);

                // Step4 - Access the sheet and iterate through rows to fetch the column in which test case name is found
                XSSFSheet sheet = workbook.getSheetAt(i);

                // Step4.1 - Create iterator for rows
                Iterator<Row> rows = sheet.iterator();
                Row firstRow = rows.next();

                // Step4.2 - Create iterator for cells
                Iterator<Cell> cells = firstRow.cellIterator();
                int j=0;
                int tcColumn=0;

                // Step4.3 - read the cell values of row no.1 against the test case name
                while (cells.hasNext())
                {
                    Cell cellValue = cells.next();
//                    System.out.println(cellValue);
                    if(cellValue.getStringCellValue().equalsIgnoreCase("TC_Name"))
                    {
                        tcColumn=j;
//                        System.out.println(tcColumn);
                    }
                    j++;
                }
                // Step5 - Fetch the data for designated test case
                while (rows.hasNext())
                {
                    Row dataRow = rows.next();
                    if(dataRow.getCell(tcColumn).getStringCellValue().equalsIgnoreCase(testCaseName))
                    {
                        Iterator<Cell> dataCellValue = dataRow.cellIterator();
                        while (dataCellValue.hasNext())
                        {
                            Cell dataOfCell = dataCellValue.next();


                            // Method1 - Extract the cell value by using try & catch

                            try
                            {
                                String testData = dataOfCell.getStringCellValue();
                                //System.out.println(testData);
                                arrayList.add(testData);
                            }
                            catch (IllegalStateException e)
                            {
                                int intTestData = (int) dataOfCell.getNumericCellValue();
                                String stringTestData = Integer.toString(intTestData);
                                //System.out.println(stringTestData);
                                arrayList.add(stringTestData);
                            }
//                          *******************************************************************************

                            // Method2 - Extract cell value by using if and else

//							CellType dataType=dataOfCell.getCellType();
//							if (dataType.toString() == "NUMERIC")
//							{
//                                int intTestData=(int) dataOfCell.getNumericCellValue();
//                                String testData = Integer.toString(intTestData);
//                                //System.out.println(testData);
//                                arrayList.add(testData);
//							}
//							else if (dataType.toString()=="STRING")
//							{
//								String testdata=dataOfCell.getStringCellValue();
//                                //System.out.println(testdata);
//                                arrayList.add(testdata);
//							}
//                         ********************************************************************************

                            //method 3 - Extract the data by converting into string first

//                            String testData=dataCellValue.next().toString().replaceAll("\\.\\d+$", "");
//                            System.out.println(testData);
//                            arrayList.add(testData);
//                         ********************************************************************************

                            //method 4 - Extract the data by dataFormatter

//							DataFormatter format =new DataFormatter();
//							String testData=format.formatCellValue(dataCellValue.next());
//							System.out.println(testData);
//                          arrayList.add(testData);
                        }
                    }
                }

            }
        }

        return arrayList;
    }
}
