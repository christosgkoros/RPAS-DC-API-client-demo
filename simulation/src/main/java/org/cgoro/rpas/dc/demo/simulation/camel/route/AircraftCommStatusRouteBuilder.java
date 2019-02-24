package org.cgoro.rpas.dc.demo.simulation.camel.route;

import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.camel.spring.SpringRouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class AircraftCommStatusRouteBuilder extends SpringRouteBuilder {

    private static final String AIRCRAFT_COMM_STATUS_CRON = "5 * * * * ? *";

    @Override
    public void configure() throws Exception {

        from("quartz://aircraftCommStatusPoller?cron=" + AIRCRAFT_COMM_STATUS_CRON)
                .to("aircraftCommStatusTransformProcessor")
                .setHeader(CxfConstants.OPERATION_NAME, constant("pushAircrafComm"))
                .to("statusApiProcessor");

    }
}