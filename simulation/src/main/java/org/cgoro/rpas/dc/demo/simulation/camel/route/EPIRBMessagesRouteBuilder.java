package org.cgoro.rpas.dc.demo.simulation.camel.route;

import io.swagger.api.SensorsApi;
import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.camel.spring.SpringRouteBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class EPIRBMessagesRouteBuilder extends SpringRouteBuilder {

    @Value(value = "${mission.epirb.messages.emission.cron}")
    private String epirbMessagesCron;

    @Override
    public void configure() throws Exception {

        from("quartz://epirbMessagesPoller?cron=" + epirbMessagesCron)
                .routeId("epirRBMessages")
                .to("EPIRBMessageTransformProcessor")
                .setHeader(CxfConstants.OPERATION_NAME, constant(SensorsApi.methods.pushEPIRB.value))
                .setHeader(CxfConstants.CAMEL_CXF_RS_USING_HTTP_API, constant(Boolean.FALSE))
                .to("cxfrs:bean:sensorsEndpoint");

    }

}
