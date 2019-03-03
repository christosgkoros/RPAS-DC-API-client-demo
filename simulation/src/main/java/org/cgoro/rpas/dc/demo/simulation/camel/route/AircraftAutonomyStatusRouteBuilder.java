package org.cgoro.rpas.dc.demo.simulation.camel.route;

import io.swagger.api.StatusApi;
import org.apache.camel.Exchange;
import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.camel.spring.SpringRouteBuilder;
import org.cgoro.rpas.dc.demo.simulation.beans.FlightPositionBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AircraftAutonomyStatusRouteBuilder extends SpringRouteBuilder {

    private static final String AIRCRAFT_AUTONOMY_STATUS_INTERVAL = "1m";
    @Value(value = "${mission.autostart}")
    private boolean missionAutoStartup;

    @Autowired
    FlightPositionBean flightPositionBean;


    @Override
    public void configure() throws Exception {

        from("timer://" + Routes.AIRCRAFT_AUTONOMY + "?fixedRate=true&delay=10s&period="+ AIRCRAFT_AUTONOMY_STATUS_INTERVAL)
                .autoStartup(missionAutoStartup)
                .startupOrder(6)
                .routeId(Routes.AIRCRAFT_AUTONOMY)
                .process(this::updateAutonomyStatus)
                .to("aircraftAutonomyStatusTransformProcessor")
                .setHeader(CxfConstants.OPERATION_NAME, constant(StatusApi.methods.pushAircraftAutonomy.value))
                .setHeader(CxfConstants.CAMEL_CXF_RS_USING_HTTP_API, constant(Boolean.FALSE))
                .to("cxfrs:bean:statusEndpoint");

    }

    private void updateAutonomyStatus(Exchange exchange) {
        updateDistanceAutononyAfterOneMinute(flightPositionBean.getGroundSpeed());
        updateTimeAutonomyAfterOneMinute();
    }

    //TODO: this does not take groundSpeed variance into account but let's say it is stable for teh duration of a minute
    //TODO: these should probably be somewhere else
    //ground speed is m/s
    private void updateDistanceAutononyAfterOneMinute(Float groundSpeed) {
        float distanceMeters = groundSpeed * 60;
        int currentAutonomy = flightPositionBean.getDistanceAutonomy();
        flightPositionBean.setDistanceAutonomy(currentAutonomy - Math.round(distanceMeters));
    }

    private void updateTimeAutonomyAfterOneMinute() {
        int currentTimeAutonomy = flightPositionBean.getTimeAutonomy();
        flightPositionBean.setTimeAutonomy(--currentTimeAutonomy);
    }
}
