package api.endpoints;

import io.restassured.RestAssured;
import io.restassured.http.ContentType; 
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import org.json.JSONObject;
import org.json.JSONTokener;


public class UserEndPoints extends BaseTest {
	static String id;
	
	RequestSpecification reqspec = RestAssured
	        .given()
	        .baseUri(Routes.baseurl)
	        .contentType(ContentType.JSON)
	        .header("Authorization", "Bearer " + str_token)
	        .header("Cookie", "session=" + str_session);
	
	
	
	// create
	public Response Create_STR() throws FileNotFoundException {
		File file = new File("src\\test\\resources\\Payload\\Strcreate.json");
		if (!file.exists()) {
			throw new FileNotFoundException("Payload file not found: " + file.getAbsolutePath());
		}
		FileReader fileReader = new FileReader(file);
		JSONTokener jsonTokener = new JSONTokener(fileReader);
		JSONObject jsonObject = new JSONObject(jsonTokener);
		Response res = given()
				.spec(reqspec)
				.body(jsonObject.toString()).
				log().all()
				.when().post(Routes.Str_posturl).then().log().all().extract()
				.response();
		
		//id = res.jsonPath().getString("data.id");
		//System.out.println("your doc id is "+ id);
		
		return res;
	}
	
	
	
	// pagging
	public Response STRPagging() throws FileNotFoundException {
		File file = new File("src\\test\\resources\\Payload\\Pagging.json");
		if (!file.exists()) {
			throw new FileNotFoundException("Payload file not found: " + file.getAbsolutePath());
		}
		FileReader fileReader = new FileReader(file);
		JSONTokener jsonTokener = new JSONTokener(fileReader);
		JSONObject jsonObject1 = new JSONObject(jsonTokener);

		Response res = given()
				.spec(reqspec)
				.body(jsonObject1.toString()).log().all().when()
				.post(Routes.Str_pagging).then().log().all().extract().response();
		return res;
	}
	
	
	
	//Department_list
	public Response Departmentlist() {
		Response res =given()
				.spec(reqspec)
				.when()
				.get(Routes.Department_list)
				.then().log().all().extract().response();
		return res;
	}
	
	
	//UOM
	public Response UOM() {
		Response res = 
				 given()
					.spec(reqspec)
				.when()
				.get(Routes.UOM_List)
				.then()
				.log().all()
				.extract().response();
		return res;
	}
	
	//Source Location
	public Response Source_list() {
		Response res =  given()
				.spec(reqspec)	
				.body("{}")
				.when()
				.post(Routes.OrgCompanyBranchList_source)
				.then()
				.log().all().extract().response();
		return res;
	}
	
	
	public Response Destination_list() {
		Response res =  given()
				.spec(reqspec)	
				.body("{}")
				.when()
				.post(Routes.OrgCompanyBranchList_destination)
				.then()
				.log().all().extract().response();
		return res;	
	}
	
	public Response update_STR(String id) throws FileNotFoundException {

	    File file = new File("src\\test\\resources\\Payload\\Strcreate.json");
	    if (!file.exists()) {
	        throw new FileNotFoundException("Payload file not found: " + file.getAbsolutePath());
	    }

	    FileReader fileReader = new FileReader(file);
	    JSONTokener jsonTokener = new JSONTokener(fileReader);
	    JSONObject jsonObject = new JSONObject(jsonTokener);
	    
	    
	    Response res =  given()
				.spec(reqspec)
	            .pathParam("id", id)   // ✅ correct path param
	            .body(jsonObject.toString())
	            .log().all()
	            .when()
	            .post(Routes.Str_update)  // ✅ use PUT for update
	            .then()
	            .log().all()
	       	    .extract().response();
	    return res;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	/*
	public Response update_STR(String id) throws FileNotFoundException {
		File file = new File("src\\test\\resources\\Payload\\Strcreate.json");
		if (!file.exists()) {
			throw new FileNotFoundException("Payload file not found: " + file.getAbsolutePath());
		}
		FileReader fileReader = new FileReader(file);
		JSONTokener jsonTokener = new JSONTokener(fileReader);
		JSONObject jsonObject = new JSONObject(jsonTokener);

		Response res = given()
				.baseUri(Routes.baseurl)
				.contentType(ContentType.JSON)
				.header("Authorization", "Bearer " + str_token)
				.header("Cookie", "session=" + str_session)	
				.body(jsonObject.toString())
				.pathParam("ids", "id")
				.body(jsonObject.toString())
				.when()
				.post(Routes.Str_update)
				.then().log().all().extract().response();
		return res;
	*/
		
	}


