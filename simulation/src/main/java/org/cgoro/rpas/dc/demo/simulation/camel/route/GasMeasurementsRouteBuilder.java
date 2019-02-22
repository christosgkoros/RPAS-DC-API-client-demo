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
import org.cgoro.rpas.dc.demo.simulation.model.csv.Measurement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class GasMeasurementsRouteBuilder extends SpringRouteBuilder {

    @Value(value = "${mission.id}")
    private String missionId;
    @Value(value = "${mission.folder}")
    private String missionsFolder;

    @Autowired
    FlightPlanBean flightPlanBean;

    public void configure() {
        DataFormat bindy = new BindyCsvDataFormat(Measurement.class);
        from("file:" + missionsFolder + "/" + missionId + "?fileName=" + Constants.MEASUREMENTS + ".csv&noop=true")
                .unmarshal(bindy)
                .multicast()
                .to("direct://initiateFlightPlan", "direct://gasMeasurementPolling");

        from("direct://gasMeasurementPolling")
                .split(body())
                .streaming()
                .delay(1000)
                .to("updateFlightPositionProcessor")
                .to("gasMeasurementTransformProcessor")
                .log("${body}")
                .setHeader(CxfConstants.OPERATION_NAME, constant("pushGasMeasurements"))
                .to("sensorApiProcessor");    }
}
