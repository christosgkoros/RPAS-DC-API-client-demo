package org.cgoro.rpas.dc.demo.simulation.camel.route;

import io.swagger.api.StatusApi;
import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.camel.spring.SpringRouteBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AircraftCommStatusRouteBuilder extends SpringRouteBuilder {

    private static final String AIRCRAFT_COMM_STATUS_INTERVAL = "1m";
    @Value(value = "${mission.autostart}")
    private boolean missionAutoStartup;

    @Override
    public void configure() throws Exception {

        from("timer://" + Routes.AIRCAFT_COMM + "?fixedRate=true&period=" + AIRCRAFT_COMM_STATUS_INTERVAL)
                .autoStartup(missionAutoStartup)
                .startupOrder(5)
                .routeId(Routes.AIRCAFT_COMM)
                .to("aircraftCommStatusTransformProcessor")
                .setHeader(CxfConstants.OPERATION_NAME, constant(StatusApi.methods.pushAircraftComm.value))
                .setHeader(CxfConstants.CAMEL_CXF_RS_USING_HTTP_API, constant(Boolean.FALSE))
                .to("cxfrs:bean:statusEndpoint");

    }
}