package org.cgoro.rpas.dc.demo.simulation.camel.process.transform;

import io.swagger.model.Gasmeasurement;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.cgoro.rpas.dc.demo.simulation.beans.FlightPositionBean;
import org.cgoro.rpas.dc.demo.simulation.common.Util;
import org.cgoro.rpas.dc.demo.simulation.model.csv.Measurement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component(value = "gasMeasurementTransformProcessor")
public class GasMeasurementTransformProcessor implements Processor {

    @Autowired
    FlightPositionBean flightPositionBean;

    @Override
    public void process(Exchange exchange){
        Measurement measurement = (Measurement) exchange.getIn().getBody();
        Gasmeasurement gasmeasurement = transformToGasmeasurement(measurement);
        exchange.getOut().setBody(gasmeasurement);
    }

    private Gasmeasurement transformToGasmeasurement(Measurement measurement) {

        int normalizedPressure = normalizePressure(measurement.getChamberP());

        Gasmeasurement gasmeasurement = new Gasmeasurement();
        gasmeasurement.setSensorAltitude(flightPositionBean.getAltitude());
        gasmeasurement.setCo2(BigDecimal.valueOf(measurement.getCo2()));
        gasmeasurement.setNO(BigDecimal.valueOf(measurement.getNo()));
        gasmeasurement.setPrecisionTimestamp(Util.getMicroTimestamp());
        gasmeasurement.setNo2(BigDecimal.valueOf(measurement.getNo2()));
        gasmeasurement.setPressure(normalizedPressure);
        gasmeasurement.setRelativeHumidity(BigDecimal.valueOf(measurement.getChamberRh()));
        gasmeasurement.setSensorLatitude(flightPositionBean.getLatitude());
        gasmeasurement.setSensorLongitude(flightPositionBean.getLongitude());
        gasmeasurement.setSo2(BigDecimal.valueOf(measurement.getSo2()));
        gasmeasurement.setTemperature(BigDecimal.valueOf(measurement.getOutsideT()));
        return gasmeasurement;
    }

    private int normalizePressure(float chamberP) {
        //TODO: user a more reactive algorithm
        return Math.round(chamberP/100);
    }
}
