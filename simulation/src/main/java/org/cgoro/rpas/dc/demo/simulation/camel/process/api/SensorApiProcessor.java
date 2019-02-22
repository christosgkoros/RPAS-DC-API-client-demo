package org.cgoro.rpas.dc.demo.simulation.camel.process.api;

import io.swagger.api.SensorsApi;
import io.swagger.model.Gasmeasurement;
import io.swagger.model.HttpSuccessAIS;
import lombok.extern.slf4j.Slf4j;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.apache.cxf.helpers.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.ws.rs.WebApplicationException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@Component(value = "sensorApiProcessor")
@Slf4j
public class SensorApiProcessor implements Processor {

    @Autowired
    SensorsApi sensorsApi;

    @Override
    public void process(Exchange exchange) throws Exception {
        Gasmeasurement gasmeasurement = (Gasmeasurement) exchange.getIn().getBody();

        try {
            HttpSuccessAIS response = sensorsApi.pushGasMeasurements(gasmeasurement);
            log.info(response.toString());
        } catch (WebApplicationException e) {
            String theString = IOUtils.toString((InputStream) e.getResponse().getEntity(), StandardCharsets.UTF_8.name());
            log.error("error pushing gas measurement: {}", theString);
        }
    }
}
