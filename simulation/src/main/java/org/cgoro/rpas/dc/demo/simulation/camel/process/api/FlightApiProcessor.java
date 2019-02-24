package org.cgoro.rpas.dc.demo.simulation.camel.process.api;

import io.swagger.api.FlightApi;
import io.swagger.model.AircraftPlan;
import io.swagger.model.AircraftPosition;
import io.swagger.model.HttpSuccessAIS;
import lombok.extern.slf4j.Slf4j;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.cxf.helpers.IOUtils;
import org.cgoro.rpas.dc.demo.simulation.beans.FlightPlanBean;
import org.cgoro.rpas.dc.demo.simulation.camel.exception.InvalidApiOperationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.ws.rs.WebApplicationException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@Component(value = "flightApiProcessor")
@Slf4j
public class FlightApiProcessor implements Processor {

    @Autowired
    FlightApi flightApi;

    @Autowired
    FlightApi flightPositionApi;

    @Autowired
    FlightPlanBean flightPlanBean;

    @Override
    public void process(Exchange exchange) throws Exception {
        Object flightObject = exchange.getIn().getBody();
        String operation = (String) exchange.getIn().getHeader(CxfConstants.OPERATION_NAME);

        HttpSuccessAIS response;
        try {
            if (operation.equals("pushAircraftPlannedPath")) {
                response = flightApi.pushAircraftPlannedPath((AircraftPlan) flightObject);
            } else if (operation.equals("pushAircraftPosition")) {
                response = flightPositionApi.pushAircraftPosition((AircraftPosition) flightObject);
            } else {
                throw new InvalidApiOperationException();
            }
            log.info(response.toString());
        } catch (WebApplicationException e) {
            String theString = IOUtils.toString((InputStream) e.getResponse().getEntity(), StandardCharsets.UTF_8.name());
            log.error("error during {}: {}", operation, theString);
        } catch (InvalidApiOperationException e) {
            log.warn("invalid flightApi operation");
            throw e;
        }
    }
}
