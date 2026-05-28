package Course;

import Files.Payload;
import Files.Reusablemethods;
import io.restassured.path.json.JsonPath;

public class ComplexJson {
	
	public static void main(String[] args) {
		
		JsonPath js=Reusablemethods.jsonParser(Payload.coursePrice());
		
		//course count
		int Count = js.getInt("courses.size()");
		System.out.println("count="+Count);
		
		//get purchase amount
		int CourseAmount=js.getInt("dashboard.purchaseAmount");
		System.out.println(CourseAmount);
		
		//Print title of first course
		String Coursetitle=js.get("courses[0].title");
		System.out.println(Coursetitle);
		
		
		//Print all courses and their prices
		int sum=0;
		int totalSum=0;
		for(int i=0;i<Count;i++) 
		{
			String titles=js.get("courses["+i+"].title");
			int prices=js.getInt("courses["+i+"].price");
			int copies=js.getInt("courses["+i+"].copies");
		//	System.out.println(titles+" = "+prices);
			
	/*		if(titles.equals("RPA")) {
				int copie = js.get("courses["+i+"].copies");
				System.out.println("Number of copies sold for RPA is "+copie);
				break;
			}*/
			
			
			sum=prices*copies;
			System.out.println("Total prices of "+titles+" ="+sum);
			totalSum += sum;
			
		}
		System.out.println(totalSum);
		if(CourseAmount==totalSum) {
			System.out.println("Testing Pass");
		}
			else {
				System.out.println("Testing Fail");		
			
		}
	}

}
