
package Course;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;

import Files.Payload;
import Files.Reusablemethods;

public class Basics {

	public static void main(String[] args) {
	// TODO Auto-generated method stub

	//Validate Add place api works as expected 
		//given - all input details
		//when -submit the api-resource and http
		//Then- validate the response
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String Createresponse=given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body(Payload.ADDplace())
		.when().post("/maps/api/place/add/json")
		.then().assertThat().statusCode(200).body("scope", equalTo("APP")).header("Content-Type", containsString("application/json")).extract().response().asString();
		
		//System.out.println(response);
		JsonPath js=Reusablemethods.jsonParser(Createresponse);
		String placeid= js.getString("place_id");
		String Scope = js.getString("scope");
		System.out.println("Place_ID = "+placeid );
		
		
		String Address = "gujarat";
		
		//Update Request 
		given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body("{\r\n"
				+ "\"place_id\":\""+placeid+"\",\r\n"
				+ "\"address\":\""+Address+"\",\r\n"
				+ "  \"name\": \"modi house\",\r\n"
				+ "  \"language\": \"hindi-IN\",\r\n"
				+ "\"key\":\"qaclick123\"\r\n"
				+ "}\r\n"
				+ "").
		when().put("maps/api/place/update/json").
		then().assertThat().log().all().statusCode(200).body("msg", equalTo("Address successfully updated"));
		
		
		//Get request
		String GetResponse =given().log().all().queryParam("key", "qaclick123").queryParam("place_id",placeid )
		.when().get("maps/api/place/get/json")
		.then().log().all().statusCode(200).extract().response().asString();
		
		
		JsonPath js1= Reusablemethods.jsonParser(GetResponse);
		String actualaddress = js1.getString("address");
		System.out.println(actualaddress);
		
		Assert.assertEquals(actualaddress, "gujarat");
		
	}

}
