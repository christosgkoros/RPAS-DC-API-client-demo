package org.cgoro.rpas.dc.demo.simulation.camel.process.transform;

import io.swagger.model.AircraftComm;
import io.swagger.model.AircraftCommCommQuality;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.cgoro.rpas.dc.demo.simulation.common.Util;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component(value = "aircraftCommStatusTransformProcessor")
public class AircraftCommStatusTransformProcessor implements Processor {

    @Override
    public void process(Exchange exchange) throws Exception {

        AircraftComm aircraftComm = new AircraftComm()
                .timestamp(Util.getMicroTimestamp())
                .commQuality(new AircraftCommCommQuality()
                        .BER(BigDecimal.ZERO)
                        .cN0(BigDecimal.ZERO)
                        .latency(BigDecimal.ZERO)
                        .PRR(BigDecimal.ZERO))
                .commType(AircraftComm.CommTypeEnum.RADIO);

        exchange.getOut().setBody(aircraftComm);

    }
}
