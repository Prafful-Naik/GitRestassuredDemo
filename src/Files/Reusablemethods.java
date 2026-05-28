package Files;

import io.restassured.path.json.JsonPath;

public class Reusablemethods {
	
	public static JsonPath jsonParser(String response ) {
		JsonPath js = new JsonPath(response);
		return js;
	}

}
