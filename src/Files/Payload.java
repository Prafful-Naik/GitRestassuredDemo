package Files;

public class Payload {
	
	public static String ADDplace() {
		return "{\r\n"
				+ "  \"location\": {\r\n"
				+ "    \"lat\": -38.383494,\r\n"
				+ "    \"lng\": 33.427362\r\n"
				+ "  },\r\n"
				+ "  \"accuracy\": 50,\r\n"
				+ "  \"name\": \"sarkar house\",\r\n"
				+ "  \"phone_number\": \"(+91) 983 893 3937\",\r\n"
				+ "  \"address\": \"29, side layout, cohen 09\",\r\n"
				+ "  \"types\": [\r\n"
				+ "    \"shoe park\",\r\n"
				+ "    \"shop\"\r\n"
				+ "  ],\r\n"
				+ "  \"website\": \"http://google.com\",\r\n"
				+ "  \"language\": \"French-IN\"\r\n"
				+ "}\r\n"
				+ "";
		
		
	}
	
	public static String Putplace() {
		return "{\r\n"
				+ "\"place_id\":\"32392cf145b15adbd4cec4fe805249a3\",\r\n"
				+ "\"address\":\"gujarat\",\r\n"
				+ "  \"name\": \"modi house\",\r\n"
				+ "  \"language\": \"hindi-IN\",\r\n"
				+ "\"key\":\"qaclick123\"\r\n"
				+ "}";
		
	}
	
	public static String coursePrice() {
		return "{\r\n"
				+ "\r\n"
				+ "\"dashboard\": {\r\n"
				+ "\r\n"
				+ "\"purchaseAmount\": 1740,\r\n"
				+ "\r\n"
				+ "\"website\": \"rahulshettyacademy.com\"\r\n"
				+ "\r\n"
				+ "},\r\n"
				+ "\r\n"
				+ "\"courses\": [\r\n"
				+ "\r\n"
				+ "{\r\n"
				+ "\r\n"
				+ "\"title\": \"Selenium Python\",\r\n"
				+ "\"price\": 50,\r\n"
				+ "\"copies\": 6\r\n"
				+ "\r\n"
				+ "},\r\n"
				+ "\r\n"
				+ "{\r\n"
				+ "\r\n"
				+ "\"title\": \"Cypress\",\r\n"
				+ "\"price\": 40,\r\n"
				+ "\"copies\": 4\r\n"
				+ "\r\n"
				+ "},\r\n"
				+ "\r\n"
				+ "{\r\n"
				+ "\r\n"
				+ "\"title\": \"Appium\",\r\n"
				+ "\"price\": 45,\r\n"
				+ "\"copies\": 10\r\n"
				+ "\r\n"
				+ "},\r\n"
				+ "{\r\n"
				+ "\r\n"
				+ "\"title\": \"RPA\",\r\n"
				+ "\"price\": 40,\r\n"
				+ "\"copies\": 11\r\n"
				+ "\r\n"
				+ "},\r\n"
				+ "{\r\n"
				+ "\r\n"
				+ "\"title\": \"Playwright\",\r\n"
				+ "\"price\": 78,\r\n"
				+ "\"copies\": 5\r\n"
				+ "\r\n"
				+ "}\r\n"
				+ "\r\n"
				+ "]\r\n"
				+ "\r\n"
				+ "}";
	}
	
	public static String jiraApiBody() {
	    return "{\n" +
	            "  \"fields\": {\n" +
	            "    \"project\": {\n" +
	            "      \"key\": \"JIR\"\n" +
	            "    },\n" +
	            "    \"summary\": \"redirection are not working.\",\n" +
	            "    \"issuetype\": {\n" +
	            "      \"name\": \"Bug\"\n" +
	            "    },\n" +
	            "    \"description\": {\n" +
	            "      \"type\": \"doc\",\n" +
	            "      \"version\": 1,\n" +
	            "      \"content\": [\n" +
	            "        {\n" +
	            "          \"type\": \"paragraph\",\n" +
	            "          \"content\": [\n" +
	            "            {\n" +
	            "              \"type\": \"text\",\n" +
	            "              \"text\": \"All the menu items are not working menu 123456 should be working.\"\n" +
	            "            }\n" +
	            "          ]\n" +
	            "        }\n" +
	            "      ]\n" +
	            "    }\n" +
	            "  }\n" +
	            "}";
	}

	}


