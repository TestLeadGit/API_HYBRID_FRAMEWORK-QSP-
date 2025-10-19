package API;

import java.io.IOException;

import org.testng.annotations.Test;

import Generic.Spec_Builder;
import Utils.Get_Property;
import io.restassured.RestAssured;
import io.restassured.specification.ResponseSpecification;

public class Get_Shopper_Runner 
{
	@Test
	public void get() throws IOException
	{
		Get_Property gp=new Get_Property();
		String url = gp.get("baseurl");
		String endpoint = gp.get("Get_Shopper_endpoint");
		String line = gp.get("get_status_line");
		String content = gp.get("content_type");
		String token = gp.get("jwtToken");
		String id = gp.get("id");
		int idn = Integer.parseInt(id);
		
		
		Spec_Builder sp=new Spec_Builder();
		ResponseSpecification res = sp.response(200, line);
		
		RestAssured.given().relaxedHTTPSValidation().auth().oauth2(token).pathParam("shopperId", idn).when().get(url+endpoint).then().spec(res).log().all();
	}

}
