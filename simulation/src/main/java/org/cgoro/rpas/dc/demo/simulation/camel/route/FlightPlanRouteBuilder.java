package org.cgoro.rpas.dc.demo.simulation.camel.route;

import io.swagger.model.AircraftPlan;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.camel.spring.SpringRouteBuilder;
import org.cgoro.rpas.dc.demo.simulation.beans.FlightPlanBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FlightPlanRouteBuilder extends SpringRouteBuilder {

    @Autowired
    FlightPlanBean flightPlanBean;

    public void configure() {

        from ("direct://initiateFlightPlan")
                .to("flightPlanTransformProcessor")
                .log("row: ${body}")
                .process(new Processor() {
                    @Override
                    public void process(Exchange exchange) throws Exception {
                        flightPlanBean.setAircraftPlan((AircraftPlan) exchange.getIn().getBody());
                        flightPlanBean.setInitialized(true);
                    }
                })
                .setHeader(CxfConstants.OPERATION_NAME, constant("pushAircraftPlannedPath"))
                .to("flightApiProcessor");
    }
}
