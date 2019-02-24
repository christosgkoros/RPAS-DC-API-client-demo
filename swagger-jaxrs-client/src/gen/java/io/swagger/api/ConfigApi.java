package io.swagger.api;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import io.swagger.model.HttpError;
import io.swagger.model.MissionInfo;
import io.swagger.model.TokenSuccess;
import org.apache.cxf.jaxrs.ext.multipart.Multipart;

import javax.ws.rs.*;
import javax.ws.rs.ext.Provider;

/**
 * RPAS DataCenter HTTPS RealTime API
 *
 * <p>Introduction ============  This specification describes the different webservices of the RPAS DC real-time API which are made available to the SPs. This interface shall be used to send additional RPAS mission data complementing the STANAG 4609 interface.  ![sequence diagram about use of real-time api](./mission_sequence.png \"Sequence diagram about use of real-time api\") 
 *
 */
@Path("/")
@Api(value = "/", description = "")
public interface ConfigApi  {

    /**
     * Get mission information in a json format
     *
     * The interest of this web service is to get all information concerning the current on-going mission directly, without connecting to the RPASDC Web user interface. It can be used to get the chatroom name, the link to mission ftp folder to release files, or the RPAS configuration status, to check which sensors are declared for that mission. 
     *
     */
    @GET
    @Path("/config/missionInfo")
    @Produces({ "application/json" })
    @ApiOperation(value = "Get mission information in a json format", tags={  })
    @ApiResponses(value = { 
        @ApiResponse(code = 200, message = ""),
        @ApiResponse(code = 400, message = "Invalid JSON message, detail in response JSON", response = HttpError.class),
        @ApiResponse(code = 401, message = "Authentication error"),
        @ApiResponse(code = 403, message = "Expired Token (valid for 24h)/ Finished Mission") })
    public MissionInfo getMissionInfo();

    /**
     * Get JWT token for the current Ongoing mission
     *
     * In order to secure the connection to the different WS, an authentication token is needed for all web services. The token is specific per LGCS and per on-going mission. Therefore, the token expires as soon as the mission status changes to \&quot;finished\&quot; or \&quot;aborted\&quot;.  To get the token, the SP shall know the LGCS username/password.  If there is no \&quot;on-going\&quot; mission declared for the LGCS identified by username/password, an error will be raised (HTTP Status 400 with error message). Note that this token can be retrieved directly from the Web User interface of RPAS DC. 
     *
     */
    @POST
    @Path("/config/missiontoken")
    @Consumes({ "application/x-www-form-urlencoded" })
    @Produces({ "application/json" })
    @ApiOperation(value = "Get JWT token for the current Ongoing mission", tags={  })
    @ApiResponses(value = { 
        @ApiResponse(code = 200, message = "Successful request. Body will contain a JSON with a valid Json Web Token ", response = TokenSuccess.class),
        @ApiResponse(code = 400, message = "Invalid JSON message, detail in response JSON", response = HttpError.class),
        @ApiResponse(code = 401, message = "Authentication error"),
        @ApiResponse(code = 403, message = "Expired Token (valid for 24h)/ Finished Mission") })
    public TokenSuccess getMissionToken(@FormParam(value = "lgcs_username")  String lgcsUsername, @FormParam(value = "password")  String password);

    public enum methods {
        getMissionToken("getMissionToken"),
        getMissionInfo("getMissionInfo");

        public String value;

        methods(String value) {
            this.value = value;
        }
    }
}

