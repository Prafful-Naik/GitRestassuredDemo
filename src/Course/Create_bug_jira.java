package Course;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.io.File;

import Files.Payload;
import Files.Reusablemethods;

public class Create_bug_jira {

	public static void main(String[] args) {
		
		
		RestAssured.baseURI="https://praffulnaik6.atlassian.net/";
		
		String IssueResponse= given()
		.header("Content-Type","application/json")
		.header("Authorization","Basic cHJhZmZ1bG5haWs2QGdtYWlsLmNvbTpBVEFUVDN4RmZHRjBKVDk0dGtiM01FQjZEelYtN3FLd0FSV0dfdjV6Xzlqa3ZLR3hXcXc3QklpN1dIQm13LUhWc2hpaVRPazB6cUxJZkN5RExOUnZlbEVVMjZFUXF0bUNCREEyZ1lrS0lrRnNSWDM5RnlQd2hzcnVsZFBFM003Z2lSSHFHOHgzemNHcmxiZXdBNkJJeWhWcGpBM0cyQVg4OVFXaUl3OUw3Wkk0c1I4NG1pZzFwOEk9QjU1NEY4ODM=")
		.body(Payload.jiraApiBody())
	    .log().all()
	    .when().post("rest/api/3/issue")
	    .then().log().all().assertThat().statusCode(201)
	    .extract().response().asString();
		
		JsonPath js=Reusablemethods.jsonParser(IssueResponse);
		String IssueID=js.getString("id");
		System.out.println(IssueID);
		
		given()
		.pathParam("key", IssueID)
		.header("X-Atlassian-Token","no-check")
		.header("Authorization","Basic cHJhZmZ1bG5haWs2QGdtYWlsLmNvbTpBVEFUVDN4RmZHRjBKVDk0dGtiM01FQjZEelYtN3FLd0FSV0dfdjV6Xzlqa3ZLR3hXcXc3QklpN1dIQm13LUhWc2hpaVRPazB6cUxJZkN5RExOUnZlbEVVMjZFUXF0bUNCREEyZ1lrS0lrRnNSWDM5RnlQd2hzcnVsZFBFM003Z2lSSHFHOHgzemNHcmxiZXdBNkJJeWhWcGpBM0cyQVg4OVFXaUl3OUw3Wkk0c1I4NG1pZzFwOEk9QjU1NEY4ODM=")
		.multiPart("file", new File("C:\\Users\\admin\\OneDrive\\Pictures\\134069844332208559.jpg")).log().all()
		.post("rest/api/3/issue/{key}/attachments")
		.then().log().all().assertThat().statusCode(200);
		
	}

}
