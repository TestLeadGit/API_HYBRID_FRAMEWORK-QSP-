package API;

import java.io.IOException;

import org.testng.annotations.Test;

import Generic.Spec_Builder;
import Utils.Get_Property;
import io.restassured.RestAssured;
import io.restassured.specification.ResponseSpecification;

public class SetPassword_Shopper_Runner 
{
	@Test
	public void Set_Password() throws IOException
	{
		Get_Property gp=new Get_Property();
		String url = gp.get("baseurl");
		String endpoint = gp.get("set_psw_ep");
		String line = gp.get("get_status_line");
		String content = gp.get("content_type");
		String tkn = gp.get("token");
		
		Spec_Builder sp=new Spec_Builder();
		ResponseSpecification res = sp.response(200, line);
		
		RestAssured.given().relaxedHTTPSValidation().header("password","Pass@1236").queryParam("token", tkn).when().post(url+endpoint).then().spec(res).log().all();
	}

}
