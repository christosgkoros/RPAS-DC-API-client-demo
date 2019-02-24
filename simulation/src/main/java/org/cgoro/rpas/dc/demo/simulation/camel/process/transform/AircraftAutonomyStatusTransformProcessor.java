package org.cgoro.rpas.dc.demo.simulation.camel.process.transform;

import io.swagger.model.AircraftAutonomy;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.cgoro.rpas.dc.demo.simulation.beans.FlightPositionBean;
import org.cgoro.rpas.dc.demo.simulation.common.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component(value = "aircraftAutonomyStatusTransformProcessor")
public class AircraftAutonomyStatusTransformProcessor implements Processor {

    @Autowired
    FlightPositionBean flightPositionBean;

    @Override
    public void process(Exchange exchange) throws Exception {

       AircraftAutonomy autonomy = new AircraftAutonomy()
                .estimateDistanceAutonomy(Integer.valueOf(flightPositionBean.getDistanceAutonomy()))
                .estimateTimeAutonomy(Integer.valueOf(flightPositionBean.getTimeAutonomy()))
                .timestamp(Util.getMicroTimestamp());
       exchange.getOut().setBody(autonomy);
    }
}
