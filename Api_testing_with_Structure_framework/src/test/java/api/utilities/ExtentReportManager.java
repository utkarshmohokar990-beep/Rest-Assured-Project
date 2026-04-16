package api.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {
	public static ExtentReports getextendreports() {
		ExtentSparkReporter ESR = new ExtentSparkReporter("Reports/extendreport.html");
		
		ESR.config().setReportName("utkarsh patil");
		ESR.config().setDocumentTitle("Product");		
		ExtentReports ER = new ExtentReports();
		ER.attachReporter(ESR);			
		ER.setSystemInfo("QA", "UM");
		return ER;
	}

}
