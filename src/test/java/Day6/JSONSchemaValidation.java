package Day6;
//open the cmd -json-server store.json then run test case

import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

/*
JSON/XML Schema Validations
Response validations -- data
Schema validation - type of data

//json ---> jsonschema converter
https://jsonformatter.org/json-to-jsonschema

Json Response (.json) ---> Json schema (.json)
XML Response (.xml) ---> xml schema (.xsd)
*/	
	
public class JSONSchemaValidation {

	@Test
    void jsonschemavalidation() {
        given()
        .when()
            .get("http://localhost:3000/book")
        .then()
            .assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("stroreJsonSchema.json"));
    }

}
