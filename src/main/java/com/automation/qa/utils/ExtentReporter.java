package com.automation.qa.utils;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReporter {

	
	public static ExtentReports generateExtentReport() {
		ExtentReports extent = new ExtentReports();
		File extentReportFile = new File(System.getProperty("user.dir") + "/test-output/ExtentReports/extentReport.html");
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(extentReportFile);
		
		sparkReporter.config().setTheme(Theme.DARK);
		sparkReporter.config().setReportName("Ecommerce Test Report");
		sparkReporter.config().setDocumentTitle("Automation Test Report");
		sparkReporter.config().setTimeStampFormat("dd/MM/yyyy hh:mm:ss");
		
		extent.attachReporter(sparkReporter);
		
		//setting the system info
		extent.setSystemInfo("Operating System", System.getProperty("os.name"));
		extent.setSystemInfo("Java Version", System.getProperty("java.version"));
		extent.setSystemInfo("User name", System.getProperty("user.name"));
		
		Properties projectprop = new Properties();
		File propertiesFile = new File(System.getProperty("user.dir")+"/src/main/java/com/automation/qa/properties/config.properties");
		try {
		FileInputStream fis = new FileInputStream(propertiesFile);
		projectprop.load(fis);
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		extent.setSystemInfo("Application Url", projectprop.getProperty("url"));
		extent.setSystemInfo("Browser Name", projectprop.getProperty("browserName"));
		extent.setSystemInfo("User Email", projectprop.getProperty("userEmail"));
		extent.setSystemInfo("Password", projectprop.getProperty("validPassword"));		
		
		return extent;		
		
	}
	
}
