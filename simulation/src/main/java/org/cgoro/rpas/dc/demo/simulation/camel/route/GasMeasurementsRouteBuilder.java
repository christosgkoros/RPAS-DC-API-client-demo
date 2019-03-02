package org.cgoro.rpas.dc.demo.simulation.camel.route;

import io.swagger.api.SensorsApi;
import org.apache.camel.LoggingLevel;
import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.camel.dataformat.bindy.csv.BindyCsvDataFormat;
import org.apache.camel.spi.DataFormat;
import org.apache.camel.spring.SpringRouteBuilder;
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

    public void configure() {
        DataFormat bindy = new BindyCsvDataFormat(Measurement.class);

        /*onException(Exception.class)
                .handled(true)
                .log(LoggingLevel.ERROR, "${exception.message}");*/

        from("file:" + missionsFolder + "/" + missionId + "?fileName=" + Constants.MEASUREMENTS + ".csv&noop=true&idempotent=false")
                //start polling the measurements and syncing
                .routeId("streamMeasurements")
                .startupOrder(2)
                .onCompletion()
                    .to("direct://end")
                    .end()
                .unmarshal(bindy)
                .split(body())
                .streaming()
                .delay(1000)
                .to("updateFlightPositionProcessor")
                .threads(10)
                .multicast()
                .streaming()
                .parallelProcessing()
                .to("direct://flightPosition", "direct://measurement");

        from("direct://measurement")
                .routeId("pollGasMeasurements")
                .to("gasMeasurementTransformProcessor")
                .setHeader(CxfConstants.OPERATION_NAME, constant(SensorsApi.methods.pushGasMeasurements.value))
                .setHeader(CxfConstants.CAMEL_CXF_RS_USING_HTTP_API, constant(Boolean.FALSE))
                .setHeader(CxfConstants.CAMEL_CXF_RS_THROW_EXCEPTION_ON_FAILURE, constant(Boolean.FALSE))
                .wireTap("cxfrs:bean:sensorsEndpoint?loggingFeatureEnabled=true&synchronous=false")
                .log("measurement ${header.correlationId}");

        from("direct://end")
                .routeId("end")
                .setBody(constant("${camelContext.stop()}"))
                .to("controlbus:language:simple?async=true");
    }

}
