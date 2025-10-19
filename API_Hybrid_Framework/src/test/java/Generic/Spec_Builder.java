package Generic;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Spec_Builder 
{
	@BeforeMethod
	public RequestSpecification request(String body,String content)
	{
		RequestSpecBuilder req=new RequestSpecBuilder();
		RequestSpecification request = req.setBody(body).setContentType(content).build();
		return request;
	}
	@AfterMethod
	public ResponseSpecification response(int code,String line)
	{
		ResponseSpecBuilder res=new ResponseSpecBuilder();
		ResponseSpecification response = res.expectStatusCode(code).expectStatusLine(line).build();
		return response;
	}

}
