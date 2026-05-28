package Course;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import Files.Reusablemethods;

public class Oauthdemo {
	
	public static void main(String[] args) {
		
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		
		 String response =RestAssured.given().formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
         .formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
         .formParam("grant_type", "client_credentials")
         .formParam("scope", "trust").log().all()
         .when().post("/oauthapi/oauth2/resourceOwner/token").asString();
		 
		 System.out.println(response);
		 System.out.println(response);
		 System.out.println(response);
		 
		 
		 JsonPath js = Reusablemethods.jsonParser(response);
		 String access_token=js.getString("access_token");
		 System.out.println(access_token);
		 
		 
		 String Coursedetailsresponse = RestAssured.given().queryParam("access_token", access_token).log().all()
		 .when().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").asString();
		 System.out.println(Coursedetailsresponse);
		 
		 
		 
		 
		
	}

}
