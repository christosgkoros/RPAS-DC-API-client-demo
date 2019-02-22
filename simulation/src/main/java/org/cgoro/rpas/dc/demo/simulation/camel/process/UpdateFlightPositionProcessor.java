package org.cgoro.rpas.dc.demo.simulation.camel.process;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.cgoro.rpas.dc.demo.simulation.beans.FlightPositionBean;
import org.cgoro.rpas.dc.demo.simulation.common.Constants;
import org.cgoro.rpas.dc.demo.simulation.model.csv.Measurement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component(value = "updateFlightPositionProcessor")
public class UpdateFlightPositionProcessor implements Processor {

    @Autowired
    FlightPositionBean flightPositionBean;

    @Override
    public void process(Exchange exchange) throws Exception {
        Measurement measurement = (Measurement) exchange.getIn().getBody();
        flightPositionBean.setLatitude(measurement.getLatitude());
        flightPositionBean.setLongitude(measurement.getLongitude());
        flightPositionBean.setGroundSpeed(Constants.GROUND_SPEED);   //TODO:telemetry data
        flightPositionBean.setHeading(Constants.HEADING);      //TODO:telemetry data

        flightPositionBean.setAltitude(Constants.ALTITUDE);      //TODO:telemetry data
    }
}
