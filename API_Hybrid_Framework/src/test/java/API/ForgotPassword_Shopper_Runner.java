package API;

import java.io.IOException;

import org.testng.annotations.Test;

import Generic.Spec_Builder;
import Utils.Get_Property;
import io.restassured.RestAssured;
import io.restassured.specification.ResponseSpecification;

public class ForgotPassword_Shopper_Runner 
{
	@Test
	public void Forgot() throws IOException
	{
		Get_Property gp=new Get_Property();
		String url = gp.get("baseurl");
		String endpoint = gp.get("forgot_psw_ep");
		String line = gp.get("get_status_line");
		String content = gp.get("content_type");
		String role = gp.get("role");
		String eml = gp.get("email");
		
		
		Spec_Builder sp=new Spec_Builder();
		ResponseSpecification res = sp.response(200, line);
		
		RestAssured.given().relaxedHTTPSValidation().headers("email",eml,"role",role).when().post(url+endpoint).then().spec(res).log().all();
		
	}
	
	

}
