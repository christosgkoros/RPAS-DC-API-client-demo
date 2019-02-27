package org.cgoro.rpas.dc.demo.simulation;

import com.google.common.reflect.TypeToken;
import io.swagger.api.SensorsApi;
import io.swagger.model.HttpSuccess;
import io.swagger.model.HttpSuccessAIS;
import okhttp3.Call;
import org.apache.camel.test.spring.CamelSpringBootRunner;
import org.apache.camel.test.spring.DisableJmx;
import org.apache.cxf.jaxrs.AbstractJAXRSFactoryBean;
import org.apache.cxf.jaxrs.client.JAXRSClientFactoryBean;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.MultipartBody;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import javax.ws.rs.core.MultivaluedHashMap;
import java.io.File;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

@RunWith(CamelSpringBootRunner.class)
// Your spring boot application with the main method
@SpringBootTest(		// Find the RouteBuilder 'SomeRouteTwo' in the package 'com.foo.bar' and nothing more
		properties = {"camel.springboot.java-routes-exclude-pattern=**/*RouteBuilder"})
@DisableJmx
public class SimulationApplicationTests {

	@Test
	public void contextLoads() {
	}

	@Autowired
	AbstractJAXRSFactoryBean sensorsEndpoint;

	@Value(value = "${cxf.jaxrs.client.address}")
	String baseAddress;

	@Autowired
	String apiToken;

	@Test
	public void imageryTest() {

		/*SensorsApi api = (SensorsApi)((JAXRSClientFactoryBean)sensorsEndpoint).create();

		Attachment imagery = new Attachment("imagery", javax.ws.rs.core.MediaType.APPLICATION_OCTET_STREAM, this.getClass().getResourceAsStream("/coca_cola.jpg"));
		String imageryMetadata = "metadata";
		List<Attachment> attachments = new ArrayList<>();
		attachments.add(imagery);
		attachments.add(new Attachment("imagery_metadata", javax.ws.rs.core.MediaType.TEXT_PLAIN, imageryMetadata));
		MultipartBody body = new MultipartBody(attachments);

		try {
			HttpSuccessAIS responseJAX = api.sensorsImageryPost(body);
			System.out.println(responseJAX);
		} catch (Exception e) {
			System.out.println("JAX failed " + e.getMessage());
		}*/
		//Assert.assertNotNull(response);
		//Assert.assertTrue(response.isSuccess());

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.MULTIPART_FORM_DATA);
		headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
		headers.add(HttpHeaders.AUTHORIZATION, "Bearer " + apiToken);

		MultiValueMap<String, Object> body2
				= new LinkedMultiValueMap<>();
		body2.add("imagery", new File(this.getClass().getResource("/coca_cola.jpg").getFile()));
		body2.add("imagery_metadata", "imagery");

		// use multipartBody with RestTemplate or WebClient
		HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body2, headers);

		String serverUrl = baseAddress + "/sensors/imagery";

		RestTemplate restTemplate = new RestTemplate();
		try {
			ResponseEntity<HttpSuccessAIS> response = restTemplate.postForEntity(serverUrl, requestEntity, HttpSuccessAIS.class);
			System.out.println(response);
		} catch (Exception e) {
			System.out.println("REST failed " + e.getMessage());
		}

		//Call call = sensorsImageryPostValidateBeforeCall(imagery, imageryMetadata, null, null);
		//Type localVarReturnType = new TypeToken<HttpSuccess>(){}.getType();
	}


		/*ApiResponse<HttpSuccess> resp = sensorsImageryPostWithHttpInfo(imagery, imageryMetadata);
		resp.getData();
	}

		*//**
		 * Push a new georeferenced image (GeoJPEG2000)
		 * Images of interest (suspect vessel, oil spill, etc) taken during a mission and which the RPAS Service Provider deems relevant to be shared with a user, shall be sent through this web service.  In order to be able to display pictures on the map at the RPAS DC level, the images must be sent in GEOJPEG2000 format.  It is recommended to send the images with the highest available resolution/quality.
		 * @param imagery The image from sensor to be pushed (GeoJPEG2000). Image has to be pushed as [formData](https://www.w3.org/TR/html401/interact/forms.html#h-17.13.4)  (required)
		 * @param imageryMetadata Imagery metadata (timestamp, frame center, comment). Detail below in **Models → ImageryMetadata**  (required)
		 * @return ApiResponse&lt;HttpSuccess&gt;
		 * @throws  If fail to call the API, e.g. server error or cannot deserialize the response body
		 *//*
		private ApiResponse<HttpSuccess> sensorsImageryPostWithHttpInfo(File imagery, String imageryMetadata) {
			Call call = sensorsImageryPostValidateBeforeCall(imagery, imageryMetadata, null, null);
			Type localVarReturnType = new TypeToken<HttpSuccess>(){}.getType();
			return apiClient.execute(call, localVarReturnType);
		}*/


}

