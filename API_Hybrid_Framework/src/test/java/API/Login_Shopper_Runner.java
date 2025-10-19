package API;

import java.io.IOException;

import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

import Generic.Spec_Builder;
import POJO.Shopper_Login_Pojo;
import Utils.Get_Property;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Login_Shopper_Runner 
{
	@Test
	public void login() throws IOException
	{
		Get_Property gp=new Get_Property();
		String eml = gp.get("email");
		String role = gp.get("role");
		String psw = gp.get("pass");
		String content = gp.get("content_type");
		String line = gp.get("get_status_line");
		String url = gp.get("baseurl");
		String endpoint = gp.get("Login_Shopper_endpoint");
		
				
		
		Shopper_Login_Pojo ls=new Shopper_Login_Pojo();
		ls.setEmail(eml);
		ls.setPassword(psw);
		ls.setRole(role);
		
		ObjectMapper obj=new ObjectMapper();
		String jsonbody = obj.writeValueAsString(ls);
		
		Spec_Builder sp=new Spec_Builder();
		RequestSpecification req = sp.request(jsonbody, content);
		ResponseSpecification res = sp.response(200, line);
		
		RestAssured.given().relaxedHTTPSValidation().spec(req).when().post(url+endpoint).then().spec(res).log().all();
	}

}
