package com.api.listeners;

import org.apache.logging.log4j.LogManager;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import org.apache.logging.log4j.Logger;

public class TestListener implements  ITestListener{
   private static final Logger logger=LogManager.getLogger(TestListener.class);
	
	
	public void onTestStart(ITestResult result) {
		logger.info("started"+result.getMethod().getMethodName());
		logger.info("Descripttion!!!"+result.getMethod().getDescription());
		
	}

	public void onTestSuccess(ITestResult result) {
		logger.info("passed!!!"+result.getMethod().getMethodName());
		
	}

	public void onTestFailure(ITestResult result) {
		logger.error("Faillled!!!"+result.getMethod().getMethodName());
		
	}

	public void onTestSkipped(ITestResult result) {
		logger.info("Skipped!!!"+result.getMethod().getMethodName());
		
	}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	public void onStart(ITestContext context) {
		logger.info(" Test suite started!!!");
	}

	public void onFinish(ITestContext context) {
		logger.info(" Test suite completed!!!");
		
	} 
	
	
}
