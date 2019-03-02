package org.cgoro.rpas.dc.demo.simulation.camel.route;

import io.swagger.api.FlightApi;
import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.camel.spring.SpringRouteBuilder;
import org.cgoro.rpas.dc.demo.simulation.beans.FlightPlanBean;
import org.cgoro.rpas.dc.demo.simulation.beans.FlightPositionBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FlightPositionRouteBuilder extends SpringRouteBuilder {

    @Autowired
    FlightPlanBean flightPlanBean;

    @Autowired
    FlightPositionBean flightPositionBean;

    @Override
    public void configure() throws Exception {

        //from("quartz://flightPositionPoller?cron=* * * * * ? *")
        from("direct://flightPosition")
                //flight position poller setup
                .routeId("flightPosition")
                .startupOrder(3)
                .process(exchange -> {
                    if (flightPlanBean.isInitialized()) {
                        exchange.getOut().setHeader("flightPlanBeanIsInitialized", Boolean.TRUE);
                    }
                })
                .choice()
                    .when(header("flightPlanBeanIsInitialized").isEqualTo(Boolean.TRUE))
                    .to("direct://pollPosition")
                .otherwise()
                    .log("Flight plan not initialized");

        from("direct://pollPosition")
                .routeId("pollPosition")
                .to("aircraftPositionTransformProcessor")
                .setHeader(CxfConstants.OPERATION_NAME, constant(FlightApi.methods.pushAircraftPosition.value))
                .setHeader(CxfConstants.CAMEL_CXF_RS_USING_HTTP_API, constant(Boolean.FALSE))
                .setHeader(CxfConstants.CAMEL_CXF_RS_THROW_EXCEPTION_ON_FAILURE, constant(Boolean.FALSE))
                .wireTap("cxfrs:bean:flightEndpoint?synchronous=false")
                .log("position ${header.correlationId}");
    }
}
