package API;

import java.io.IOException;
import java.lang.runtime.ObjectMethods;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

import Generic.Spec_Builder;
import POJO.Shopper_Profile_Pojo;
import Utils.Get_Property;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Create_Shopper_Runner 
{
	@Test
	public void Create() throws IOException
	{
		String ran_em = RandomStringUtils.randomAlphanumeric(6)+"@gmail.com";
		Shopper_Profile_Pojo s=new Shopper_Profile_Pojo();
		s.setCity("Bangalore");
		s.setCountry("India");
		s.setEmail(ran_em);
		s.setFirstName("Alphaa");
		s.setGender("MALE");
		s.setLastName("Alphaa");
		s.setPassword("Abcde@123");
		s.setPhone("9861234557");
		s.setState("Karnataka");
		s.setZoneId("ALPHA");
		
		ObjectMapper obj=new ObjectMapper();
		String jsonbody = obj.writerWithDefaultPrettyPrinter().writeValueAsString(s);
		
		Get_Property gp=new Get_Property();
		String urlbase = gp.get("baseurl");
		String endpoint1 = gp.get("Create_Shopper_endpoint");
		String line = gp.get("create_status_line");
		String content = gp.get("content_type");
		
		Spec_Builder sp=new Spec_Builder();
		RequestSpecification req = sp.request(jsonbody, content);
		ResponseSpecification res = sp.response(201, line);
		
		RestAssured.given().relaxedHTTPSValidation().spec(req).
		when().post(urlbase+endpoint1).then().spec(res).log().all();
	}

}
