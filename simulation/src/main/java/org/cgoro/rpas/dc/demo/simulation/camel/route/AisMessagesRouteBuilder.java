package org.cgoro.rpas.dc.demo.simulation.camel.route;

import io.swagger.api.SensorsApi;
import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.camel.spring.SpringRouteBuilder;
import org.cgoro.rpas.dc.demo.simulation.common.Constants;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class AisMessagesRouteBuilder extends SpringRouteBuilder {

    @Value(value = "${mission.id}")
    private String missionId;
    @Value(value = "${mission.folder}")
    private String missionsFolder;
    @Value(value = "${mission.ais.messages.emission.cron}")
    private String aisMessagesInterval;
    @Value(value = "${mission.autostart}")
    private boolean missionAutoStartup;

    @Override
    public void configure() throws Exception {
        //DataFormat bindy = new BindyCsvDataFormat(AisMessage.class);
        //from("file:" + missionsFolder + "/" + missionId + "?fileName=" + Constants.AIS_MESSAGE + ".csv&noop=true")
        //        .unmarshal(bindy)
        //        .process(exchange -> {
        //            AisMessage ais = exchange.getIn().getBody();
        //            exchange.getOut().setBody(ais.getMessage());
        //         })
        from("timer://" + Routes.AIS_MESSAGE + "?fixedRate=true&delay=" + aisMessagesInterval +"&period=" + aisMessagesInterval)
                .autoStartup(missionAutoStartup)
                .routeId(Routes.AIS_MESSAGE)
                .process(exchange -> exchange.getOut().setBody(String.format(Constants.AIS_MESSAGE_PAYLOAD, String.valueOf(Instant.now().getEpochSecond()))))
                .setHeader(CxfConstants.OPERATION_NAME, constant(SensorsApi.methods.pushAIS))
                .setHeader(CxfConstants.CAMEL_CXF_RS_USING_HTTP_API, constant(Boolean.FALSE))
                .to("cxfrs:bean:sensorsEndpoint");

    }
}
