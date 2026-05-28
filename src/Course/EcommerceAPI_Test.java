package Course;

import static io.restassured.RestAssured.given;

import java.io.File;

import Files.Reusablemethods;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import pojo.Createorder;
import pojo.LoginRequest;
import pojo.LoginResponse;


public class EcommerceAPI_Test {
	
	public static void main(String[] args) {
		
	RequestSpecification req=new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").setContentType(ContentType.JSON).build();
	
	LoginRequest loginreq=new LoginRequest();
	loginreq.setUserEmail("praffulnaik2709@gmail.com");
	loginreq.setUserPassword("Prafful@2020");
	
	
	RequestSpecification reqlogin=given().log().all().spec(req).body(loginreq);
	
	LoginResponse loginResponse =reqlogin.when().post("/api/ecom/auth/login")
	.then().log().all().extract().response().as(LoginResponse.class);
	
	System.out.println("Token = "+loginResponse.getToken());
	String token=loginResponse.getToken();
	System.out.println("userId = "+loginResponse.getUserId());
	String userid=loginResponse.getUserId();
	
	RequestSpecification Createproductreq=new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addHeader("authorization",token).build();
	File f = new File("C:/Users/admin/OneDrive/Pictures/Screenshots/laptop.png");
	System.out.println(f.exists());
	RequestSpecification reqcreateproduct=given().log().all().spec(Createproductreq).param("productName", "Laptop")
			.param("productAddedBy", userid)
			.param("productCategory", "Electronic")
			.param("productSubCategory", "PC")
			.param("productPrice", "45500")
			.param("productDescription", "Lenovo")
			.param("productFor", "Prafful").multiPart("productImage",new File("C:/Users/admin/OneDrive/Documents/laptop.png"));
	
	String createproductresponse = reqcreateproduct.when().post("/api/ecom/product/add-product")
	.then().log().all().extract().response().asString();
	
	JsonPath js=Reusablemethods.jsonParser(createproductresponse);
	String productId= js.get("productId");
	System.out.println("productId "+ productId);
	
	
	//create order 
	RequestSpecification Createorderreq=new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addHeader("authorization",token).build();
	
	
	Createorder	createorder=new Createorder();
	createorder.setCountry("India");
	createorder.setProductOrderId(productId);
	
	RequestSpecification reqforcreateorder = given().log().all().spec(Createorderreq).body(createorder);
			
    String	Createorderresponse =reqforcreateorder.when().post("/api/ecom/order/create-order")
	.then().log().all().extract().response().asString();
    System.out.println("Createorderresponse " +Createorderresponse);
    
    JsonPath js1= Reusablemethods.jsonParser(Createorderresponse);
   
    
    System.out.println("getProductOrderedId " + js1.get("productOrderId"));
	
	}
}
