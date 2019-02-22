package org.cgoro.rpas.dc.demo.simulation.beans;

import io.swagger.model.AircraftPlan;
import lombok.Data;
import org.cgoro.rpas.dc.demo.simulation.model.csv.AisData;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Data
public class FlightPlanBean {

    private AircraftPlan aircraftPlan;
    private List<AisData> aisDataList;
    private boolean initialized;
}
