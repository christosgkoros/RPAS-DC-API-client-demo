package org.cgoro.rpas.dc.demo.simulation.camel.route;

import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.camel.spring.SpringRouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class SensorStatusRouteBuilder extends SpringRouteBuilder {

    private static final String SENSOR_STATUS_CRON = "1 * * * * ? *";

    @Override
    public void configure() throws Exception {

        from("quartz://sensorStatusPoller?cron=" + SENSOR_STATUS_CRON)
                .to("sensorStatusTransformProcessor")
                .setHeader(CxfConstants.OPERATION_NAME, constant("pushStatus"))
                .to("sensorApiProcessor");

    }
}