package io.swagger.api;

import io.swagger.model.*;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import javax.ws.rs.*;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.MediaType;
import org.apache.cxf.jaxrs.ext.multipart.*;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponses;
import io.swagger.annotations.ApiResponse;
import io.swagger.jaxrs.PATCH;

/**
 * RPAS DataCenter HTTPS RealTime API
 *
 * <p>Introduction ============  This specification describes the different webservices of the RPAS DC real-time API which are made available to the SPs. This interface shall be used to send additional RPAS mission data complementing the STANAG 4609 interface.  ![sequence diagram about use of real-time api](./mission_sequence.png \"Sequence diagram about use of real-time api\") 
 *
 */
@Path("/")
@Api(value = "/", description = "")
public interface FlightApi  {

    /**
     * Push a new rpas flight plan
     *
     * The flight plan shall be composed of an array of waypoints which are ordered sequentially.  Each waypoint is defined with the following parameters:   1. ID (example: 01, 02, 03, etc...); numbered sequentially.   2. Description (just a string, example: Loiter, Return Home, ...)   3. Coordinates (lat, lon, alt)  In addition an activated property allows to define the current active waypoint, if any. The current active waypoint can be a waypoint part of the flight plan, an additional discrete waypoint not part of the flight plan or none, in case there is no active waypoint.  Possible values for the property:   1. an ID of one of waypoints part of the flight plan   2. a discrete navigation point (lon/lat/alt) in a list   3. &#x60;null&#x60; if no waypoint is active. That means the provider is not      navigating using waypoints method. Other possible means are \&quot;hold      flight altitude, speed and heading\&quot; or \&quot;manual\&quot; which is not      managed by the RPAS-DC. 
     *
     */
    @POST
    @Path("/flight/plan")
    @Consumes({ "application/json" })
    @Produces({ "application/json" })
    @ApiOperation(value = "Push a new rpas flight plan", tags={  })
    @ApiResponses(value = { 
        @ApiResponse(code = 200, message = "Successful request. Body will contain a JSON with detail of ingest DataCenter ", response = HttpSuccess.class),
        @ApiResponse(code = 400, message = "Invalid JSON message, detail in response JSON", response = HttpError.class),
        @ApiResponse(code = 401, message = "Authentication error"),
        @ApiResponse(code = 403, message = "Expired Token (valid for 24h)/ Finished Mission") })
    public HttpSuccessAIS pushAircraftPlannedPath(AircraftPlan aircraftPlannedPath);

    /**
     * Push a new rpas position report
     *
     * In order to have the track of the RPAS continuously displayed at the level of the RPAS-DC, the SP shall send via this web service the position of the RPAS at the rate of once per second.  The RPAS position is also contained in the KLV of the STANAG4609 video, but in case the video stream is down/off (which could be the case for several hours during transit) the position of the RPAS would not be sent. This webservice was created to overcome this issue.  This message shall include the following information on the RPAS position:   - longitude, latitude and altitude (WGS84 / EPSG 4326)   - Ground speed of the airborne platform in m/s (as tag 56 in MISB ST0601.11)   - Aircraft heading angle, relative between longitudinal axis     and True North measured in the horizontal plane in degrees     (as tag 5 in MISB ST0601.11)  The rpas position has to be provided through this interface throughout the whole flight. 
     *
     */
    @POST
    @Path("/flight/position")
    @Consumes({ "application/json" })
    @Produces({ "application/json" })
    @ApiOperation(value = "Push a new rpas position report", tags={  })
    @ApiResponses(value = { 
        @ApiResponse(code = 200, message = "Successful request. Body will contain a JSON with detail of ingest DataCenter ", response = HttpSuccess.class),
        @ApiResponse(code = 400, message = "Invalid JSON message, detail in response JSON", response = HttpError.class),
        @ApiResponse(code = 401, message = "Authentication error"),
        @ApiResponse(code = 403, message = "Expired Token (valid for 24h)/ Finished Mission") })
    public HttpSuccessAIS pushAircraftPosition(AircraftPosition aircraftPosition);

    public enum methods {
        pushAircraftPlannedPath("pushAircraftPlannedPath"),
        pushAircraftPosition("pushAircraftPosition");

        public String value;

        methods(String value) {
            this.value = value;
        }
    }
}

