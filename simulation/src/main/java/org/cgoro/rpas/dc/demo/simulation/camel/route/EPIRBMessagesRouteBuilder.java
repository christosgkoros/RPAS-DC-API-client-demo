package org.cgoro.rpas.dc.demo.simulation.camel.route;

import io.swagger.api.SensorsApi;
import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.camel.spring.SpringRouteBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class EPIRBMessagesRouteBuilder extends SpringRouteBuilder {

    @Value(value = "${mission.epirb.messages.emission.cron}")
    private String epirbMessagesInterval;
    @Value(value = "${mission.autostart}")
    private boolean missionAutoStartup;

    @Override
    public void configure() throws Exception {

        from("timer://"+ Routes.EPIRB_MESSAGE+"?fixedRate=true&delay=" + epirbMessagesInterval + "&period=" + epirbMessagesInterval)
                .autoStartup(missionAutoStartup)
                .routeId(Routes.EPIRB_MESSAGE)
                .to("EPIRBMessageTransformProcessor")
                .setHeader(CxfConstants.OPERATION_NAME, constant(SensorsApi.methods.pushEPIRB.value))
                .setHeader(CxfConstants.CAMEL_CXF_RS_USING_HTTP_API, constant(Boolean.FALSE))
                .to("cxfrs:bean:sensorsEndpoint");

    }

}
