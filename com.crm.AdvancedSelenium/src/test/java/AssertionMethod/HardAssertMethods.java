package AssertionMethod;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;

import org.testng.annotations.Test;

public class HardAssertMethods {
  @Test
	public void main() {
		String expected_data= "sahil";
		String actual_data = "sahilllll";
		assertNotEquals(expected_data, actual_data,"testcase fail");
		assertEquals(expected_data, actual_data);
		System.out.println("testcase pass");
		System.out.println("testcase pass");
		System.out.println("testcase pass");
	}
}
