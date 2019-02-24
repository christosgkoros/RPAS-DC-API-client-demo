package org.cgoro.rpas.dc.demo.simulation.camel.process.transform;

import io.swagger.model.SensorStatus;
import io.swagger.model.SensorsStatus;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.cgoro.rpas.dc.demo.simulation.common.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component(value = "sensorStatusTransformProcessor")
public class SensorStatusTransformProcessor implements Processor {

    @Autowired
    List<SensorStatus> sensorStatusList;

    @Override
    public void process(Exchange exchange) throws Exception {

        SensorsStatus sensorsStatus = new SensorsStatus();
        sensorsStatus.setNumberOfSensors(sensorStatusList.size()   );
        sensorsStatus.setTimestamp(Util.getMicroTimestamp());
        sensorsStatus.setSensors(sensorStatusList);

        exchange.getOut().setBody(sensorsStatus);
    }
}
