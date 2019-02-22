package org.cgoro.rpas.dc.demo.simulation.camel.process.transform;


import io.swagger.model.AircraftPlan;
import io.swagger.model.WayPoint;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.cgoro.rpas.dc.demo.simulation.beans.FlightPlanBean;
import org.cgoro.rpas.dc.demo.simulation.model.csv.AisData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.LinkedList;
import java.util.List;

@Component(value = "flightPlanTransformProcessor")
public class FlightPlanTransformProcessor implements Processor {

    @Autowired
    FlightPlanBean flightPlanBean;

    @Override
    public void process(Exchange exchange) throws Exception {
        List<AisData> aisDataList = (List<AisData>) exchange.getIn().getBody();
        AircraftPlan flightPlan = transformToFlightPlan(aisDataList);
        exchange.getOut().setBody(flightPlan);
    }

    private AircraftPlan transformToFlightPlan(List<AisData> aisDataList) {

        List<WayPoint> wayPoints = new LinkedList<>();
        List<AisData> aisDataListFiltered = new LinkedList<>();
        for (int i = 0; i < aisDataList.size(); i++ ) {
            AisData aisData = aisDataList.get(i);
            if (NumberUtils.isNumber(aisData.getLatitude()) && NumberUtils.isNumber(aisData.getLongitude())) {
                WayPoint wayPoint = new WayPoint();
                wayPoint.setAltitude(20.10f);//TODO: where to define this?
                wayPoint.setLatitude(Float.valueOf(aisData.getLatitude()));
                wayPoint.setLongitude(Float.valueOf(aisData.getLongitude()));
                wayPoint.setDescription("A description");
                wayPoint.setId(i);
                wayPoints.add(wayPoint);
                aisDataListFiltered.add(aisData);
            }
        }
        flightPlanBean.setAisDataList(aisDataListFiltered);
        AircraftPlan aircraftPlan = new AircraftPlan();
        aircraftPlan.setActivated("true");
        aircraftPlan.setTimestamp(Instant.now().toEpochMilli());
        aircraftPlan.setWaypoints(wayPoints);
        return aircraftPlan;
    }
}
