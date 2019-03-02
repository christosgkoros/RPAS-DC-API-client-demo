package org.cgoro.rpas.dc.demo.simulation;

import io.swagger.model.AircraftPlan;
import org.apache.camel.CamelContext;
import org.apache.camel.EndpointInject;
import org.apache.camel.ProducerTemplate;
import org.apache.camel.builder.AdviceWithRouteBuilder;
import org.apache.camel.component.mock.MockEndpoint;
import org.apache.camel.test.spring.*;
import org.cgoro.rpas.dc.demo.simulation.camel.route.Routes;
import org.cgoro.rpas.dc.demo.simulation.model.csv.Measurement;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.core.io.ClassPathResource;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;

@ActiveProfiles({"test"})
@RunWith(CamelSpringBootRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@Import(ApiConfiguration.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@DisableJmx
public class SimulationApplicationTest {

	@Autowired
	private CamelContext camelContext;


	private static final String MOCK_FROM = "direct:from";
	@EndpointInject(uri = MOCK_FROM)
	private ProducerTemplate producer;
	private final String MOCK_RESULT = "mock:result";
	@EndpointInject(uri = MOCK_RESULT)
	private MockEndpoint resultEndpoint;

	@Test
	public void contextLoads() {
	}


	@Test
	public void measurementsRoute() throws Exception {
		camelContext.stopRoute(Routes.FLIGHT_PLAN);
		camelContext.getRouteDefinition(Routes.STREAM_MEASUREMENTS)
				.autoStartup(true)
				.adviceWith(camelContext, new AdviceWithRouteBuilder() {
					@Override
					public void configure() throws Exception {
						replaceFromWith(MOCK_FROM);
						interceptSendToEndpoint("direct:*")
								.skipSendToOriginalEndpoint()
								.to(MOCK_RESULT);
						onException(Exception.class).maximumRedeliveries(0);
					}
				});
		//9 messages x 2 (multicast) + 1 end message
		//camelContext.startRoute(GasMeasurementsRouteBuilder.STREAM_MEASUREMENTS);
		resultEndpoint.expectedMessageCount(19);
		resultEndpoint.message(0).body().isInstanceOf(Measurement.class);
		producer.sendBody(new ClassPathResource("/mission/1/measurements.csv").getFile());
		resultEndpoint.assertIsSatisfied();
		Measurement measurement= resultEndpoint.getExchanges().get(0).getIn().getBody(Measurement.class);
		Assert.assertTrue(measurement.getCo2() == 857.355932203);
	}

	@Test
	public void flightPlanRoute() throws Exception {
		camelContext.getRouteDefinition(Routes.FLIGHT_PLAN)
				.autoStartup(true)
				.adviceWith(camelContext, new AdviceWithRouteBuilder() {
					@Override
					public void configure() throws Exception {
						replaceFromWith(MOCK_FROM);
						interceptSendToEndpoint("cxfrs:*")
								.skipSendToOriginalEndpoint()
								.to(MOCK_RESULT);
					}
				});
		resultEndpoint.expectedMessageCount(1);
		resultEndpoint.allMessages().body().isInstanceOf(AircraftPlan.class);
		producer.sendBody(new ClassPathResource("/mission/1/aisdata.csv").getFile());
		resultEndpoint.assertIsSatisfied();
		AircraftPlan aircraftPlan = resultEndpoint.getExchanges().get(0).getIn().getBody(AircraftPlan.class);
		Assert.assertTrue(aircraftPlan.getWaypoints().get(0).getLatitude().compareTo(37.8775f) == 0);
	}

}

