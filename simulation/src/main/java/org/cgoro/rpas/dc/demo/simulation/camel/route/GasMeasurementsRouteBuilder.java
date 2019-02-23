package org.cgoro.rpas.dc.demo.simulation.camel.route;

import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.camel.dataformat.bindy.csv.BindyCsvDataFormat;
import org.apache.camel.spi.DataFormat;
import org.apache.camel.spring.SpringRouteBuilder;
import org.cgoro.rpas.dc.demo.simulation.common.Constants;
import org.cgoro.rpas.dc.demo.simulation.model.csv.Measurement;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class GasMeasurementsRouteBuilder extends SpringRouteBuilder {

    @Value(value = "${mission.id}")
    private String missionId;
    @Value(value = "${mission.folder}")
    private String missionsFolder;

    public void configure() {
        DataFormat bindy = new BindyCsvDataFormat(Measurement.class);
        from("file:" + missionsFolder + "/" + missionId + "?fileName=" + Constants.MEASUREMENTS + ".csv&noop=true")
                .unmarshal(bindy)
                .split(body())
                .streaming()
                .delay(1000)
                .to("updateFlightPositionProcessor")
                .multicast()
                .to("direct://flightPosition", "direct://measurement");

        from("direct://measurement")
                .to("gasMeasurementTransformProcessor")
                .log("${body}")
                .setHeader(CxfConstants.OPERATION_NAME, constant("pushGasMeasurements"))
                .to("sensorApiProcessor");    }
}
