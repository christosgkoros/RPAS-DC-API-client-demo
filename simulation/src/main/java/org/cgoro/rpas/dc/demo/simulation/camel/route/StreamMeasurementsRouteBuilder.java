package org.cgoro.rpas.dc.demo.simulation.camel.route;

import org.apache.camel.dataformat.bindy.csv.BindyCsvDataFormat;
import org.apache.camel.spi.DataFormat;
import org.apache.camel.spring.SpringRouteBuilder;
import org.cgoro.rpas.dc.demo.simulation.common.Constants;
import org.cgoro.rpas.dc.demo.simulation.model.csv.Measurement;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class StreamMeasurementsRouteBuilder extends SpringRouteBuilder {


    @Value(value = "${mission.id}")
    private String missionId;
    @Value(value = "${mission.folder}")
    private String missionsFolder;
    @Value(value = "${mission.autostart}")
    private boolean missionAutoStartup;

    public void configure() {
        DataFormat bindy = new BindyCsvDataFormat(Measurement.class);

        from("file:" + missionsFolder + "/" + missionId + "?fileName=" + Constants.MEASUREMENTS + ".csv&noop=true&idempotent=false")
                .autoStartup(missionAutoStartup)
                //start polling the measurements and syncing
                .routeId(Routes.STREAM_MEASUREMENTS)
                .startupOrder(2)
                .onCompletion()
                    .to("direct://"+ Routes.SHUTDOWN)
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
                .to("direct://" + Routes.AIRCRAFT_POSITION, "direct://"+ Routes.GAS_MEASUREMENT);

    }

}
