package org.cgoro.rpas.dc.demo.simulation.camel.process.api;

import io.swagger.api.SensorsApi;
import io.swagger.model.EPIRBMessage;
import io.swagger.model.Gasmeasurement;
import io.swagger.model.HttpSuccessAIS;
import io.swagger.model.SensorsStatus;
import lombok.extern.slf4j.Slf4j;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.cxf.helpers.IOUtils;
import org.cgoro.rpas.dc.demo.simulation.camel.exception.InvalidApiOperationException;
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

    @Autowired
    SensorsApi sensorsMeasurementApi;

    @Override
    public void process(Exchange exchange) throws Exception {
        Object sensorObject = exchange.getIn().getBody();
        String operation = (String) exchange.getIn().getHeader(CxfConstants.OPERATION_NAME);

        HttpSuccessAIS response;
        try {
            if (operation.equals("pushGasMeasurements")) {
                response = sensorsMeasurementApi.pushGasMeasurements((Gasmeasurement) sensorObject);
            } else if (operation.equals("pushAIS")) {
                response = sensorsApi.pushAIS((String) sensorObject);
            } else if (operation.equals("pushStatus")) {
                response = sensorsApi.pushStatus((SensorsStatus) sensorObject);
            } else if (operation.equals("pushEPIRB")) {
                response = sensorsApi.pushEPIRB((EPIRBMessage) sensorObject);
            } else {
                throw new InvalidApiOperationException();
            }
            log.info(response.toString());
        } catch (WebApplicationException e) {
            String theString = IOUtils.toString((InputStream) e.getResponse().getEntity(), StandardCharsets.UTF_8.name());
            log.error("error during {}: {}", operation, theString);
        } catch (InvalidApiOperationException e) {
            log.warn("invalid sensorApi operation");
            throw e;
        }
    }
}
