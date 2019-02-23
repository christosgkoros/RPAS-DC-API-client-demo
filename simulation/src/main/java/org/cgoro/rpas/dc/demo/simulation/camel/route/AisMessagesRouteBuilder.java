package org.cgoro.rpas.dc.demo.simulation.camel.route;

import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.camel.spring.SpringRouteBuilder;
import org.cgoro.rpas.dc.demo.simulation.common.Constants;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AisMessagesRouteBuilder extends SpringRouteBuilder {

    @Value(value = "${mission.id}")
    private String missionId;
    @Value(value = "${mission.folder}")
    private String missionsFolder;

    @Override
    public void configure() throws Exception {
        //DataFormat bindy = new BindyCsvDataFormat(AisMessage.class);
        //from("file:" + missionsFolder + "/" + missionId + "?fileName=" + Constants.AIS_MESSAGES + ".csv&noop=true")
        //        .unmarshal(bindy)
        //        .process(exchange -> {
        //            AisMessage ais = exchange.getIn().getBody();
        //            exchange.getOut().setBody(ais.getMessage());
        //         })
        from("quartz://aisMessagesPoller?cron=* 1/5 * * * ? *")
                .process(exchange -> {
                    exchange.getOut().setBody(Constants.AIS_MESSAGE_PAYLOAD);
                })
                .setHeader(CxfConstants.OPERATION_NAME, constant("pushAIS"))
                .to("sensorApiProcessor");

    }
}
