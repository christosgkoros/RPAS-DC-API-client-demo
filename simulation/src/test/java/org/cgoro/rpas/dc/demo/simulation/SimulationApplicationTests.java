package org.cgoro.rpas.dc.demo.simulation;

import io.swagger.api.SensorsApi;
import io.swagger.model.HttpSuccess;
import io.swagger.model.HttpSuccessAIS;
import org.apache.cxf.jaxrs.AbstractJAXRSFactoryBean;
import org.apache.cxf.jaxrs.client.JAXRSClientFactoryBean;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.MultipartBody;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.web.client.RestTemplate;

import javax.ws.rs.core.MediaType;
import java.util.ArrayList;
import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
public class SimulationApplicationTests {

	@Test
	public void contextLoads() {
	}

	@Autowired
	AbstractJAXRSFactoryBean sensorsEndpoint;

	@Test
	public void imageryTest() {

		/*SensorsApi api = (SensorsApi)((JAXRSClientFactoryBean)sensorsEndpoint).create();

		Attachment imagery = new Attachment("imagery", MediaType.APPLICATION_OCTET_STREAM, this.getClass().getResourceAsStream("/coca_cola.jpg"));
		String imageryMetadata = "metadata";
		List<Attachment> attachments = new ArrayList<>();
		attachments.add(imagery);
		attachments.add(new Attachment("imagery_metadata", MediaType.TEXT_PLAIN, imageryMetadata));
		MultipartBody body = new MultipartBody(attachments);

		HttpSuccess response = api.sensorsImageryPost(imagery, imageryMetadata);

		Assert.assertNotNull(response);
		Assert.assertTrue(response.isSuccess());*/


	}

}

