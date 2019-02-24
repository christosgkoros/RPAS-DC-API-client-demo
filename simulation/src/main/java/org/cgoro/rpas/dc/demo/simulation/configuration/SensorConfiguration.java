package org.cgoro.rpas.dc.demo.simulation.configuration;

import io.swagger.model.SensorStatus;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Configuration
public class SensorConfiguration {

    private static final int TRANSMISSION_STATUS_ACTIVE = 1;
    private static final int TRANSMISSION_STATUS_SENDING = 2;
    private static final int TRANSMISSION_STATUS_INACTIVE = 0;

    @Value(value = "${mission.active.sensors:}")
    private String activeSensorsList;
    @Value(value = "${mission.sending.sensors:}")
    private String sendingSensorsList;
    @Value(value = "${mission.inactive.sensors:}")
    private String inactiveSensorsList;


    @Bean
    List<SensorStatus> sensorStatusList() {
        List<SensorStatus> sensorStatusList = new ArrayList<>();
        boolean active = true;
        if (!activeSensorsList.isEmpty())
            sensorStatusList.addAll(getSensorsByTransmissionStatusAndActivationStatus(activeSensorsList, TRANSMISSION_STATUS_ACTIVE, active));
        if (!sendingSensorsList.isEmpty())
            sensorStatusList.addAll(getSensorsByTransmissionStatusAndActivationStatus(sendingSensorsList, TRANSMISSION_STATUS_SENDING, active));
        if (!inactiveSensorsList.isEmpty())
            sensorStatusList.addAll(getSensorsByTransmissionStatusAndActivationStatus(inactiveSensorsList, TRANSMISSION_STATUS_INACTIVE, !active));

        return sensorStatusList;
    }

    private List<SensorStatus> getSensorsByTransmissionStatusAndActivationStatus(String sendingSensorsS, int transmissionStatus, boolean isActivated) {
        return Arrays.stream(sendingSensorsS.split(","))
                .map(s -> {
                    SensorStatus status = new SensorStatus();
                    status.setSensor(s);
                    status.setActivated(isActivated);
                    status.setTransmission(transmissionStatus);
                    return status;
                }).collect(Collectors.toList());
    }

}
