package org.cgoro.rpas.dc.demo.simulation.camel.process.transform;


import io.swagger.model.AircraftPlan;
import io.swagger.model.WayPoint;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.cgoro.rpas.dc.demo.simulation.beans.FlightPlanBean;
import org.cgoro.rpas.dc.demo.simulation.common.Constants;
import org.cgoro.rpas.dc.demo.simulation.common.Util;
import org.cgoro.rpas.dc.demo.simulation.model.csv.Measurement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.List;

@Component(value = "flightPlanTransformProcessor")
public class FlightPlanTransformProcessor implements Processor {

    @Autowired
    FlightPlanBean flightPlanBean;

    @Override
    public void process(Exchange exchange) throws Exception {
        List<Measurement> measurementList = (List<Measurement>) exchange.getIn().getBody();
        AircraftPlan flightPlan = transformToFlightPlan(measurementList);
        exchange.getOut().setBody(flightPlan);
    }

    private AircraftPlan transformToFlightPlan(List<Measurement> measurementList) {

        List<WayPoint> wayPoints = new LinkedList<>();

        List<Integer> waypointIndexes = defineWaypointIndexes(measurementList.size());
        for( Integer i : waypointIndexes){
            Measurement measurement = measurementList.get(i);
            WayPoint wayPoint = new WayPoint();
            wayPoint.setAltitude(Constants.ALTITUDE);//TODO: telemetry data
            wayPoint.setLatitude(measurement.getLatitude());
            wayPoint.setLongitude(measurement.getLongitude());
            wayPoint.setDescription("A description " + i);
            wayPoint.setId(i);
            wayPoints.add(wayPoint);
        }

        AircraftPlan aircraftPlan = new AircraftPlan();
        aircraftPlan.setActivated("true");
        aircraftPlan.setTimestamp(Util.getMicroTimestamp());
        aircraftPlan.setWaypoints(wayPoints);
        return aircraftPlan;
    }

    private List<Integer> defineWaypointIndexes(int size) {
        List<Integer> indexList = new LinkedList<>();
        for (int i = 0; i < size; i=i+Constants.WAYPOINT_STEP) {
            if (i != size-1) {
                indexList.add(i);
            }
        }
        indexList.add(size-1);
        return indexList;
    }
}
