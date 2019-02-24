package org.cgoro.rpas.dc.demo.simulation.camel.process.transform;


import io.swagger.model.AircraftPlan;
import io.swagger.model.WayPoint;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.apache.commons.lang3.math.NumberUtils;
import org.cgoro.rpas.dc.demo.simulation.beans.FlightPlanBean;
import org.cgoro.rpas.dc.demo.simulation.common.Constants;
import org.cgoro.rpas.dc.demo.simulation.common.Util;
import org.cgoro.rpas.dc.demo.simulation.model.csv.AisData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.List;

@Component(value = "flightPlanTransformProcessor")
public class FlightPlanTransformProcessor implements Processor {

    @Autowired
    private FlightPlanBean flightPlanBean;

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
                wayPoint.setAltitude(Constants.ALTITUDE);//TODO: telemetry data
                wayPoint.setLatitude(Float.valueOf(aisData.getLatitude()));
                wayPoint.setLongitude(Float.valueOf(aisData.getLongitude()));
                wayPoint.setDescription("A description for" + i);
                wayPoint.setId(i);
                wayPoints.add(wayPoint);
                aisDataListFiltered.add(aisData);
            }
        }
        flightPlanBean.setAisDataList(aisDataList);
        AircraftPlan aircraftPlan = new AircraftPlan();
        aircraftPlan.setActivated("0");
        aircraftPlan.setTimestamp(Util.getMicroTimestamp());
        aircraftPlan.setWaypoints(wayPoints);
        return aircraftPlan;
    }
}