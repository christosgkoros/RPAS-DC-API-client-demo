package org.cgoro.rpas.dc.demo.simulation.camel.route;

import io.swagger.model.AircraftPosition;
import io.swagger.model.WayPoint;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.camel.spring.SpringRouteBuilder;
import org.cgoro.rpas.dc.demo.simulation.beans.FlightPlanBean;
import org.cgoro.rpas.dc.demo.simulation.beans.FlightPositionBean;
import org.cgoro.rpas.dc.demo.simulation.model.csv.AisData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;

@Component
public class FlightPositionRouteBuilder extends SpringRouteBuilder {

    @Autowired
    FlightPlanBean flightPlanBean;

    @Autowired
    FlightPositionBean flightPositionBean;

    @Override
    public void configure() throws Exception {

        from("quartz://flightPositionPoller?cron=* * * * * ? *")
                .process(new Processor() {
                    @Override
                    public void process(Exchange exchange) throws Exception {
                        if (flightPlanBean.isInitialized()) {
                            exchange.getOut().setHeader("flightPlanBeanIsInitialized", true);
                        }
                    }
                })
                .choice()
                    .when(header("flightPlanBeanIsInitialized").isEqualTo(true))
                    .to("direct://pollPosition")
                .otherwise()
                    .log("Flight plan not initialized");

        from("direct://pollPosition")
                .process(new Processor() {
                    @Override
                    public void process(Exchange exchange) throws Exception {

                        WayPoint firstWayPoint = flightPlanBean.getAircraftPlan().getWaypoints().get(0);
                        AisData firstAisData = flightPlanBean.getAisDataList().get(0);
                        flightPositionBean.setAltitude(firstWayPoint.getAltitude());
                        flightPositionBean.setLatitude(firstWayPoint.getLatitude());
                        flightPositionBean.setLongitude(firstWayPoint.getLongitude());
                        flightPositionBean.setHeading(Float.valueOf(firstAisData.getTrueheading()));
                        flightPositionBean.setGroundSpeed(10.50f); //TODO: how to calculate this?

                        AircraftPosition aircraftPosition = new AircraftPosition();
                        aircraftPosition.setAltitude(firstWayPoint.getAltitude());
                        aircraftPosition.setLatitude(firstWayPoint.getLatitude());
                        aircraftPosition.setLongitude(firstWayPoint.getLongitude());
                        aircraftPosition.setHeading(Float.valueOf(firstAisData.getTrueheading()));
                        aircraftPosition.setGroundSpeed(20.1f); //TODO: how to calculate this?
                        aircraftPosition.setTimestamp(Instant.now().toEpochMilli());

                        exchange.getOut().setBody(aircraftPosition);
                    }
                })
                .setHeader(CxfConstants.OPERATION_NAME, constant("pushAircraftPosition"))
                .to("flightApiProcessor");
    }
}
