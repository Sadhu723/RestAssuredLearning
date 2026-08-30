package Day5;
//Session 5: API Testing | RestAssured | Parsing XML Response Body | File Upload & Download API's

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;

public class ParsingXMLResponse {

	
	//@Test
    void testXMLResponse()
    {
        //Approach1 

		/*
		given()

		.when()
		    .get("http://restapi.adequateshop.com/api/Traveler?page=1")   //getting 500 thats y falling
		.then()
		    .statusCode(200)
		    //.header("Content-Type", "application/xml; charset=utf-8")
		    .body("TravelerInformationResponse.page", equalTo("1"))
		    .body("TravelerInformationResponse.travelers.Travelerinformation[0].name", equalTo("Vijay Bharath Reddy"));
          */  
		
		
		
		
		//Approach2

		Response res=
		given()

		.when()
		    .get("http://restapi.adequateshop.com/api/Traveler?page=1"); //getting 500 thats y falling

		Assert.assertEquals(res.getStatusCode(), 200);
		Assert.assertEquals(res.header("Content-Type"), "application/xml; charset=utf-8");

		String pageNo=res.xmlPath().get("TravelerInformationResponse.page").toString();
		Assert.assertEquals(pageNo, "1");

		String travelName=res.xmlPath().get("TravelerInformationResponse.travelers.Travelerinformation[0].name").toString();
		Assert.assertEquals(travelName, "Vijay Bharath Reddy");
    }
	
	
	
	
	@Test
	void testXMLResponseBody()

	{
	    Response res=
	    given()

	    .when()
	        .get("http://restapi.adequateshop.com/api/Traveler?page=1");

	    XmlPath xmlobj=new XmlPath(res.asString());

	    //Verify total number of travellers
	    List<String> travellers=xmlobj.getList("TravelerInformationResponse.travelers.Travelerinformation");
	    Assert.assertEquals(travellers.size(),10);
	    
	  //verify traveller name is present in response
	    List<String> traveller_names=xmlobj.getList("TravelerInformationResponse.travelers.Travelerinformation.name");

	    boolean status=false;
	    for(String travellername:traveller_names)
	    {
	        if(travellername.equals("Vijay Bharath Reddy"))
	        {
	            status=true;
	            break;
	        }
	    }

	    Assert.assertEquals(status,true);
	    
	    

	}
}
