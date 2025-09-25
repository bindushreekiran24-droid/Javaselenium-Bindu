package runners;

import org.testng.annotations.Test;

import generic.BasePage;

public class Teatcase01 extends BasePage
{
@Test
public void runMyTestcase()
{
	System.out.println(driver.getTitle());
	System.out.println(driver.getCurrentUrl());
}
}
