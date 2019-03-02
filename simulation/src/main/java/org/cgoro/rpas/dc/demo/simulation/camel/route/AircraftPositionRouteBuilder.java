package org.cgoro.rpas.dc.demo.simulation.camel.route;

import io.swagger.api.FlightApi;
import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.camel.spring.SpringRouteBuilder;
import org.cgoro.rpas.dc.demo.simulation.beans.FlightPlanBean;
import org.cgoro.rpas.dc.demo.simulation.beans.FlightPositionBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AircraftPositionRouteBuilder extends SpringRouteBuilder {

    @Autowired
    FlightPlanBean flightPlanBean;

    @Autowired
    FlightPositionBean flightPositionBean;

    @Override
    public void configure() throws Exception {

        from("direct://"+ Routes.AIRCRAFT_POSITION)
                .routeId(Routes.AIRCRAFT_POSITION)
                .to("aircraftPositionTransformProcessor")
                .setHeader(CxfConstants.OPERATION_NAME, constant(FlightApi.methods.pushAircraftPosition.value))
                .setHeader(CxfConstants.CAMEL_CXF_RS_USING_HTTP_API, constant(Boolean.FALSE))
                .setHeader(CxfConstants.CAMEL_CXF_RS_THROW_EXCEPTION_ON_FAILURE, constant(Boolean.FALSE))
                .wireTap("cxfrs:bean:flightEndpoint?synchronous=false")
                .log("position ${header.correlationId}");
    }
}
