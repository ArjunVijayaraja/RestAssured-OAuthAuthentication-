package oAuthAuthenticationLearning;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

public class GetDetailsfromAnEndPointUsingToken {
	
	@Test(priority =1)
	void getData()
	{
		RestAssured.baseURI = "https://rahulshettyacademy.com/";
		Properties prop = new Properties();
		try {
			InputStream is = getClass().getClassLoader().getResourceAsStream("config.properties");
			prop.load(is);
			
			String res = given()
				.formParam("client_id", prop.getProperty("auth.client_id"))
				.formParam("client_secret",prop.getProperty("auth.client_secret"))
				.formParam("grant_type",prop.getProperty("auth.grant_type"))
				.formParam("scope",prop.getProperty("auth.scope"))
			.when()
				.post("oauthapi/oauth2/resourceOwner/token")
			.then()
				.log().all().assertThat().statusCode(200).extract().response().asString();
			
			JsonPath js = new JsonPath(res);
			String token = js.getString("access_token");
			System.out.println("The Token is : "+token);
			
			given()
				.queryParam("access_token",token)
			.when()
				.get("oauthapi/getCourseDetails")
			.then()
				.log().body();
				
		}
		catch(Exception e)
		{
			
		}
	}

}
