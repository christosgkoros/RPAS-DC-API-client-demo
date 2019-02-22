package org.cgoro.rpas.dc.demo.simulation.camel.route;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.camel.spring.SpringRouteBuilder;
import org.cgoro.rpas.dc.demo.simulation.beans.FlightPlanBean;
import org.cgoro.rpas.dc.demo.simulation.beans.FlightPositionBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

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
                .to("aircraftPositionTransformProcessor")
                .setHeader(CxfConstants.OPERATION_NAME, constant("pushAircraftPosition"))
                .to("flightApiProcessor");
    }
}
