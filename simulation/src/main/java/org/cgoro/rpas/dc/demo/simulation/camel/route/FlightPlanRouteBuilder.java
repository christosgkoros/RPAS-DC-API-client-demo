package org.cgoro.rpas.dc.demo.simulation.camel.route;

import io.swagger.model.AircraftPlan;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.camel.dataformat.bindy.csv.BindyCsvDataFormat;
import org.apache.camel.spi.DataFormat;
import org.apache.camel.spring.SpringRouteBuilder;
import org.cgoro.rpas.dc.demo.simulation.beans.FlightPlanBean;
import org.cgoro.rpas.dc.demo.simulation.common.Constants;
import org.cgoro.rpas.dc.demo.simulation.model.csv.AisData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class FlightPlanRouteBuilder extends SpringRouteBuilder {

    @Value(value = "${mission.id}")
    private String missionId;
    @Value(value = "${mission.folder}")
    private String missionsFolder;

    @Autowired
    FlightPlanBean flightPlanBean;

    public void configure() {
        DataFormat bindy = new BindyCsvDataFormat(AisData.class);
        from("file:" + missionsFolder + "/" + missionId + "?fileName=" + Constants.AISDATA + ".csv&noop=true")
                .unmarshal(bindy)
                .to("flightPlanTransformProcessor")
                .log("row: ${body}")
                .process(new Processor() {
                    @Override
                    public void process(Exchange exchange) throws Exception {
                        flightPlanBean.setAircraftPlan((AircraftPlan) exchange.getIn().getBody());
                        flightPlanBean.setInitialized(true);
                    }
                })
                .setHeader(CxfConstants.OPERATION_NAME, constant("pushAircraftPlannedPath"))
                .to("flightApiProcessor");
    }
}
