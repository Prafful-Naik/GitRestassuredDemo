package Course;

import org.testng.Assert;
import org.testng.annotations.Test;


import Files.Payload;
import Files.Reusablemethods;
import io.restassured.path.json.JsonPath;

public class SumValidation {
	
	

	//public static void main(String[] args) {
	
	@Test
	public void sumofCourses() {
		
		JsonPath js=Reusablemethods.jsonParser(Payload.coursePrice());
		
		int Count = js.getInt("courses.size()");
		int CourseAmount=js.getInt("dashboard.purchaseAmount");
		
		int sum=0;
		int totalSum=0;
		for(int i=0;i<Count;i++) 
		{
			String titles=js.get("courses["+i+"].title");
			int prices=js.getInt("courses["+i+"].price");
			int copies=js.getInt("courses["+i+"].copies");
			
			sum=prices*copies;
			System.out.println("Total prices of "+titles+" ="+sum);
			totalSum += sum;
			
			
		}
		System.out.println(totalSum );
		Assert.assertEquals(totalSum, CourseAmount);
	
		
	}
}


