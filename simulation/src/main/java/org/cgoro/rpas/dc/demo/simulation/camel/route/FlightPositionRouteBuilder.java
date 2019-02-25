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
                .startupOrder(2)
                .process(exchange -> {
                    if (flightPlanBean.isInitialized()) {
                        exchange.getOut().setHeader("flightPlanBeanIsInitialized", true);
                    }
                })
                .choice()
                    .when(header("flightPlanBeanIsInitialized").isEqualTo(true))
                    .to("direct://pollPosition")
                .otherwise()
                    .log("Flight plan not initialized");

        from("direct://pollPosition")
                .to("aircraftPositionTransformProcessor")
                .setHeader(CxfConstants.OPERATION_NAME, constant(FlightApi.methods.pushAircraftPosition.value))
                .setHeader(CxfConstants.CAMEL_CXF_RS_USING_HTTP_API, constant(Boolean.FALSE))
                .to("cxfrs:bean:flightEndpoint")
                .log("position pushed");
    }
}
