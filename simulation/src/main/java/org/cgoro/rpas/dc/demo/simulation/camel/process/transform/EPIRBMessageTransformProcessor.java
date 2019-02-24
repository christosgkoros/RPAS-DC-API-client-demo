package org.cgoro.rpas.dc.demo.simulation.camel.process.transform;

import io.swagger.model.EPIRBMessage;
import io.swagger.model.EPIRBMessageIdentifier;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.cgoro.rpas.dc.demo.simulation.beans.FlightPositionBean;
import org.cgoro.rpas.dc.demo.simulation.common.Constants;
import org.cgoro.rpas.dc.demo.simulation.common.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Random;
import java.util.UUID;

@Component(value = "EPIRBMessageTransformProcessor")
public class EPIRBMessageTransformProcessor implements Processor {




    @Autowired
    FlightPositionBean flightPositionBean;

    @Override
    public void process(Exchange exchange) throws Exception {

        EPIRBMessage epirbMessage = new EPIRBMessage()
                .country(Constants.COUNTRY_CODE_GR)
                .identifier(new EPIRBMessageIdentifier()
                        .id(UUID.randomUUID().toString())
                        .protocolCode(5)
                        .typeId(UUID.randomUUID().toString()))
                .latitude(flightPositionBean.getLatitude()+ gerRandomDistancePrecisison())
                .longitude(flightPositionBean.getLongitude()+ gerRandomDistancePrecisison())
                .receptionDate(Util.getMicroTimestamp())
                .rawPayload(Constants.EPIRB_MESSAGE_PAYLOAD);

        exchange.getOut().setBody(epirbMessage);

    }

    private float gerRandomDistancePrecisison() {
        return (float) new Random().nextInt(5) / 10;
    }
}
