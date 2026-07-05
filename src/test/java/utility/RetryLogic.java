package utility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryLogic implements IRetryAnalyzer
{

	int initialCount=0;
	int retryCount=0;
	@Override
	public boolean retry(ITestResult result) 
	{
		if(initialCount<retryCount)//0 to 1 , 1 to 2
		{
			initialCount++;
			return true;  //retry 2 time , 1 to 2 retry count dyacha fkt 
		}
		return false;  //if false not run anf it's true run 
	}

}
 
