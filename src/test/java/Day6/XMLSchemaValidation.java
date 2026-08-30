package Day6;

import org.testng.annotations.Test;

import io.restassured.matcher.RestAssuredMatchers;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;


//xml to xsd converter
//https://www.convertsimple.com/convert-xml-to-xsd-xml-schema/
	
public class XMLSchemaValidation {
	
	@Test
    void xmlSchemavalidation()
    {
        given()

        .when()
            .get("http://restapi.adequateshop.com/api/Traveler")
        .then()
            .assertThat().body(RestAssuredMatchers.matchesXsdInClasspath("traveler.xsd"));
    }

}
// this will not give the output due to invalid Traveler.xsd 
// not able to find xml body for this http://restapi.adequateshop.com/api/Traveler and convert to xsd