package Day3;


import static io.restassured.RestAssured.given;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

import org.testng.annotations.Test;

public class CookiesDemo {
	//this test case has to be fail
	//@Test(priority=1)
	void testCookies()

	{

	    given()

	    .when()
	        .get("https://www.google.com/")

	    .then()
	        .cookie("AEC","AakniGOLxRQC9fgiGmjPYFT76_mMHEZC-z_5xRB2ApPi8Ag2HZdJvBWMxZU")
	        .log().all();
	}
	
	
	@Test(priority=2)
	void getCookiesInfo()
	{

	    Response res=given()

	    .when()
	        .get("https://www.google.com/");

	    //get single cookie info
	    //String cookie_value=res.getCookie("AEC");
	    //System.out.println("Value of cookie is===>"+cookie_value);

	    //get all cookies info
	    Map<String,String> cookies_values=res.getCookies();

	    //System.out.println(cookies_values.keySet());

	    for(String k:cookies_values.keySet())
	    {
	        String cookie_value=res.getCookie(k);
	        System.out.println(k+"        "+cookie_value);
	    }

	}
	
}
