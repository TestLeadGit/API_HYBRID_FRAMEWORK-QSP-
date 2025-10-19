package API;

import java.io.IOException;

import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

import Generic.Spec_Builder;
import POJO.Shopper_Profile_Pojo;
import Utils.Get_Property;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Update_Shopper_Runner 
{
	@Test
	public void Update() throws IOException
	{
		Shopper_Profile_Pojo s=new Shopper_Profile_Pojo();
		s.setCity("Bangalore");
		s.setCountry("India");
		s.setEmail("saroj999@gmail.com");
		s.setFirstName("Alpha_Beta");
		s.setGender("MALE");
		s.setLastName("Alpha");
		s.setPassword("Abcdf@123");
		s.setPhone("9861234556");
		s.setState("Karnataka");
		s.setZoneId("ALPHA");
		
		ObjectMapper obj=new ObjectMapper();
		String jsonbody = obj.writerWithDefaultPrettyPrinter().writeValueAsString(s);
		
		Get_Property gp=new Get_Property();
		String urlbase = gp.get("baseurl");
		String endpoint1 = gp.get("update_shopper_endpoint");
		String line = gp.get("update_status_line");
		String content = gp.get("content_type");
		int id_num = Integer.parseInt(gp.get("id"));
		String tkn = gp.get("jwtToken");
		
		Spec_Builder sp=new Spec_Builder();
		RequestSpecification req = sp.request(jsonbody, content);
		ResponseSpecification res = sp.response(200, line);
		
		RestAssured.given().relaxedHTTPSValidation().spec(req).auth().oauth2(tkn).pathParam("shopperId", id_num).
		when().patch(urlbase+endpoint1).then().spec(res).log().all();
	}

}
