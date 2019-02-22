package org.cgoro.rpas.dc.demo.simulation.camel.process.transform;

import io.swagger.model.AircraftPosition;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.cgoro.rpas.dc.demo.simulation.beans.FlightPositionBean;
import org.cgoro.rpas.dc.demo.simulation.common.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("aircraftPositionTransformProcessor")
public class AircraftPositionTransformProcessor implements Processor {

    @Autowired
    FlightPositionBean flightPositionBean;

    @Override
    public void process(Exchange exchange) throws Exception {

        AircraftPosition aircraftPosition = new AircraftPosition();
        aircraftPosition.setAltitude(flightPositionBean.getAltitude());
        aircraftPosition.setLatitude(flightPositionBean.getLatitude());
        aircraftPosition.setLongitude(flightPositionBean.getLongitude());
        aircraftPosition.setHeading(flightPositionBean.getHeading());
        aircraftPosition.setGroundSpeed(flightPositionBean.getGroundSpeed());
        aircraftPosition.setTimestamp(Util.getMicroTimestamp());

        exchange.getOut().setBody(aircraftPosition);
    }
}

