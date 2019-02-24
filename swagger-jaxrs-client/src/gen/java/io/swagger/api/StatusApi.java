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
public interface StatusApi  {

    /**
     * Get datacenter stream reception status
     *
     * As the STANAG 4609 streams are sent over UDP protocol, there is no return status to check if the streams are correctly received. The object of this web service is to enable SP to check if these streams are well received by the RPAS DC. There is one status per stream sensor configured for the current mission. 
     *
     */
    @GET
    @Path("/status/dcstreamstatus")
    @Produces({ "application/json" })
    @ApiOperation(value = "Get datacenter stream reception status", tags={  })
    @ApiResponses(value = { 
        @ApiResponse(code = 200, message = ""),
        @ApiResponse(code = 400, message = "Invalid JSON message, detail in response JSON", response = HttpError.class),
        @ApiResponse(code = 401, message = "Authentication error"),
        @ApiResponse(code = 403, message = "Expired Token (valid for 24h)/ Finished Mission") })
    public DCStreamStatus getDCStreamStatus();

    /**
     * Push a aircraft autonomy status
     *
     * This web service allows the end user to have information on the autonomy of the RPAS. Depending on the autonomy displayed, the user will know if the scope of the mission can be extended or vice-versa.  The message includes the estimated remaining flight time and distance. It shall be sent at a rate of 1 message per minute. 
     *
     */
    @POST
    @Path("/status/aircraftautonomy")
    @Consumes({ "application/json" })
    @Produces({ "application/json" })
    @ApiOperation(value = "Push a aircraft autonomy status", tags={  })
    @ApiResponses(value = { 
        @ApiResponse(code = 200, message = "Successful request. Body will contain a JSON with detail of ingest DataCenter ", response = HttpSuccess.class),
        @ApiResponse(code = 400, message = "Invalid JSON message, detail in response JSON", response = HttpError.class),
        @ApiResponse(code = 401, message = "Authentication error"),
        @ApiResponse(code = 403, message = "Expired Token (valid for 24h)/ Finished Mission") })
    public HttpSuccessAIS pushAircraftAutonomy(AircraftAutonomy aircraftAutonomy);

    /**
     * Push aircraft communication status
     *
     * The interest of this WS is to know from end user side what is the communication channel used between RPAS and LGCS (RADIO or SATCOM) and what is the signal quality of this communication channel. It will enable end users to better understand why the video stream is degraded for example.  It should be updated every minute, and as soon as the communication channel changes from RADIO to SATCOM for instance. 
     *
     */
    @POST
    @Path("/status/aircraftcomm")
    @Consumes({ "application/json" })
    @Produces({ "application/json" })
    @ApiOperation(value = "Push aircraft communication status", tags={  })
    @ApiResponses(value = { 
        @ApiResponse(code = 200, message = "Successful request. Body will contain a JSON with detail of ingest DataCenter ", response = HttpSuccess.class),
        @ApiResponse(code = 400, message = "Invalid JSON message, detail in response JSON", response = HttpError.class),
        @ApiResponse(code = 401, message = "Authentication error"),
        @ApiResponse(code = 403, message = "Expired Token (valid for 24h)/ Finished Mission") })
    public HttpSuccessAIS pushAircraftComm(AircraftComm aircraftComm);

    public enum methods {
        getDCStreamStatus("getDCStreamStatus"),
        pushAircraftAutonomy("pushAircraftAutonomy"),
        pushAircraftComm("pushAircraftComm");

        public String value;

        methods(String value) {
            this.value = value;
        }
    }
}

