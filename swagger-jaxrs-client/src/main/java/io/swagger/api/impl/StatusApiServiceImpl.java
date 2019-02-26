package io.swagger.api.impl;

import io.swagger.api.StatusApi;
import io.swagger.model.*;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * RPAS DataCenter HTTPS RealTime API
 *
 * <p>Introduction ============  This specification describes the different webservices of the RPAS DC real-time API which are made available to the SPs. This interface shall be used to send additional RPAS mission data complementing the STANAG 4609 interface.  ![sequence diagram about use of real-time api](./mission_sequence.png \"Sequence diagram about use of real-time api\") 
 *
 */
public class StatusApiServiceImpl implements StatusApi {
    /**
     * Get datacenter stream reception status
     *
     * As the STANAG 4609 streams are sent over UDP protocol, there is no return status to check if the streams are correctly received. The object of this web service is to enable SP to check if these streams are well received by the RPAS DC. There is one status per stream sensor configured for the current mission. 
     *
     */
    public DCStreamStatus getDCStreamStatus() {

        DCStreamStatus dcStreamStatus = new DCStreamStatus();
        dcStreamStatus.setSuccess(true);
        dcStreamStatus.setTimestamp(Instant.now().toEpochMilli());
        dcStreamStatus.addSensorsItem(new DCStreamStatusSensors().name("test").receiveData(true).receptionBandwidth(BigDecimal.TEN));

        return dcStreamStatus;
    }
    
    /**
     * Push a aircraft autonomy status
     *
     * This web service allows the end user to have information on the autonomy of the RPAS. Depending on the autonomy displayed, the user will know if the scope of the mission can be extended or vice-versa.  The message includes the estimated remaining flight time and distance. It shall be sent at a rate of 1 message per minute. 
     *
     */
    public HttpSuccessAIS pushAircraftAutonomy(AircraftAutonomy aircraftAutonomy) {


        return new HttpSuccessAIS().nbReceiveData(0).success(true);
    }
    
    /**
     * Push aircraft communication status
     *
     * The interest of this WS is to know from end user side what is the communication channel used between RPAS and LGCS (RADIO or SATCOM) and what is the signal quality of this communication channel. It will enable end users to better understand why the video stream is degraded for example.  It should be updated every minute, and as soon as the communication channel changes from RADIO to SATCOM for instance. 
     *
     */
    public HttpSuccessAIS pushAircraftComm(AircraftComm aircraftComm) {


        return new HttpSuccessAIS().nbReceiveData(0).success(true);
    }
    
}

