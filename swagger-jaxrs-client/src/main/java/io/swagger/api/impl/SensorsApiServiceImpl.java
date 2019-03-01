package io.swagger.api.impl;

import io.swagger.api.*;
import io.swagger.model.EPIRBMessage;
import java.io.File;
import io.swagger.model.Gasmeasurement;
import io.swagger.model.HttpError;
import io.swagger.model.HttpSuccess;
import io.swagger.model.HttpSuccessAIS;
import io.swagger.model.SensorsStatus;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import javax.ws.rs.*;
import javax.ws.rs.core.Response;
import org.apache.cxf.jaxrs.model.wadl.Description;
import org.apache.cxf.jaxrs.model.wadl.DocTarget;

import org.apache.cxf.jaxrs.ext.multipart.*;

import io.swagger.annotations.Api;

/**
 * RPAS DataCenter HTTPS RealTime API
 *
 * <p>Introduction ============  This specification describes the different webservices of the RPAS DC real-time API which are made available to the SPs. This interface shall be used to send additional RPAS mission data complementing the STANAG 4609 interface.  ![sequence diagram about use of real-time api](./mission_sequence.png \"Sequence diagram about use of real-time api\") 
 *
 */
public class SensorsApiServiceImpl implements SensorsApi  {
    /**
     * Push newly received AIS messages
     *
     * The objective of this web service is to send in real time the AIS messages received on board the RPAS during the mission. These messages have to be sent with a maximum latency of one second, and in the NMEAv4 format with date in tag prefix (tag “c”, value: unix timestamp of the reception of message). A set of messages can be sent in a single request.  The NMEA AIS Message encoding is described in these standards:    - [ITU-R M.1371-5](https://www.itu.int/dms_pubrec/itu-r/rec/m/R-REC-M.1371-5-201402-I!!PDF-E.pdf)     (annex 8)        - NMEA 0183 (section 7 for tags and annex C.2.1 for payload encoding     in NMEA format)     Another description of the AIVDM and NMEAv4 tags is available here (free access):   - http://catb.org/gpsd/AIVDM.html 
     *
     */
    public HttpSuccessAIS pushAIS(String aisMessages) {
        
        return new HttpSuccessAIS().nbReceiveData(0).success(true);
    }
    
    /**
     * Push newly received EPIRB messages
     *
     * The objective of this web service is to send in real time any EPIRB alert received on the RPAS to the DC. These messages have to be sent with a maximum latency of one second, in decoded form and if possible with raw payload in base64 encoding. Raw payloads are described in the [Cospas-Sarsat C/S T.001 - Issue 4] Annex A and B  (http://cospas-sarsat.int/images/stories/SystemDocs/Current/CS-T001-MAY-2017.pdf). The types of messages to be transmitted are:  - User-Location protocol (section A3.3.4)  - Standard-Location Protocols (section A3.3.5)  - National Location Protocols (section A3.3.6)  **The 121.5Mhz EPIRB beacon decoding will be described later.** 
     *
     */
    public HttpSuccessAIS pushEPIRB(EPIRBMessage epirbMessages) {


        return new HttpSuccessAIS().nbReceiveData(0).success(true);
    }
    
    /**
     * Push a new set of gas measurements
     *
     * For OP06/Lot2, a gas measurement sensor is installed onboard the RPAS. This webservice shall be used to continuously push CO2, SO2, NO2, NO measurements in realtime throughout the mission. Not to be confused with the THETIS Ship Emissions report provided through /reports/shipemissions which is sent once per ship measured. 
     *
     */
    public HttpSuccessAIS pushGasMeasurements(Gasmeasurement gasMeasurement) {


        return new HttpSuccessAIS().nbReceiveData(0).success(true);
    }
    
    /**
     * Current status of RPAS sensors (EO, IR, Radar, AIS, EPIRB, etc...)
     *
     * The objective of this web service is to send information to the RPAS-DC on the On/Off and transmission status of each sensor installed on the RPAS. For instance, if a given sensor is Off it is expected that no data shall be available on the RPAS-DC and no action is needed by the user. In case the sensor is ON and no data is available, the user should report it.  This message shall be sent at 1 minute rate.  The list of sensors loaded on the RPAS for a given mission is configured in the RPAS-DC at the beginning of the mission and is accessible using /config/missioninfo and/or through the web interface. 
     *
     */
    public HttpSuccessAIS pushStatus(SensorsStatus sensorsStatus) {


        return new HttpSuccessAIS().nbReceiveData(0).success(true);
    }
    
    /**
     * Push a new georeferenced image (GeoJPEG2000)
     *
     * Images of interest (suspect vessel, oil spill, etc) taken during a mission and which the RPAS Service Provider deems relevant to be shared with a user, shall be sent through this web service.  In order to be able to display pictures on the map at the RPAS DC level, the images must be sent in GEOJPEG2000 format.  It is recommended to send the images with the highest available resolution/quality. 
     *
     */
    public HttpSuccessAIS sensorsImageryPost(MultipartBody body) {


        return new HttpSuccessAIS().nbReceiveData(0).success(true);
    }
    
}

