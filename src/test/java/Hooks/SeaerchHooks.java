package Hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.Scenario;

public class SeaerchHooks {
	
	@Before(value="@smoke",order=1)
	public static void setup() {
		System.out.println("Launch the browser ");
	}
	
	@BeforeStep(order=2)
	public static void setup1(Scenario sc) {
		System.out.println(sc.getName());
		System.out.println("Screentake for the methodname ");
		
	}
	
	
	@AfterStep(order=2)
	public static void setup2(Scenario sc) {
		System.out.println(sc.getName());
		System.out.println("After screenshot refresh page ");
		
	}
	
	
	@After(value="@smoke",order=1)
	public static void teardown() {
		System.out.println("Closed the browser ");
	}

}
