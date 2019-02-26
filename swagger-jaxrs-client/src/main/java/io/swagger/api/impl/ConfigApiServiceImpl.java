package io.swagger.api.impl;

import io.swagger.api.*;
import io.swagger.model.HttpError;
import io.swagger.model.MissionInfo;
import io.swagger.model.TokenSuccess;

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
public class ConfigApiServiceImpl implements ConfigApi {
    /**
     * Get mission information in a json format
     *
     * The interest of this web service is to get all information concerning the current on-going mission directly, without connecting to the RPASDC Web user interface. It can be used to get the chatroom name, the link to mission ftp folder to release files, or the RPAS configuration status, to check which sensors are declared for that mission. 
     *
     */
    public MissionInfo getMissionInfo() {

        return new MissionInfo().chatRoomName("test").comment("test").emsaId("15123").status(MissionInfo.StatusEnum.ONGOING);
    }
    
    /**
     * Get JWT token for the current Ongoing mission
     *
     * In order to secure the connection to the different WS, an authentication token is needed for all web services. The token is specific per LGCS and per on-going mission. Therefore, the token expires as soon as the mission status changes to \&quot;finished\&quot; or \&quot;aborted\&quot;.  To get the token, the SP shall know the LGCS username/password.  If there is no \&quot;on-going\&quot; mission declared for the LGCS identified by username/password, an error will be raised (HTTP Status 400 with error message). Note that this token can be retrieved directly from the Web User interface of RPAS DC. 
     *
     */
    public TokenSuccess getMissionToken(String lgcsUsername, String password) {

        return new TokenSuccess().success(true).jwt("eyJhbGciOiJIUzUxMiIsInR5cCI6IkpXVCJ9.eyJwb3J0cyI6W1siSVIiLCI2MDM0Il0sWyJFTyIsIjYwMzMiXV0sImV4cCI6MTU1MDY2MDY0MiwicGF0aCI6Ii9mdHBfZGF0YS9kYXRhL0RlcGxveW1lbnRfQUxUVVNfTU9ENi9NaXNzaW9uXzEyMzQ1IiwidG9waWNzIjpbImFpc19wb3NfdmlkZW8iLCJmb290cHJpbnQiLCJzdWxwaHVyX3ZpZGVvIiwiYWlzX3N0YXRpYyIsImZsaWdodHBhdGgiLCJiYW5kd2l0aCIsInBheWxvYWQiLCJmbGlnaHRfcGxhbl92aWRlbyIsInRpbWVzdGFtcCIsImZvb3RwcmludF92aWRlbyIsInRhcmdldCIsInNlbnNvciIsImdlb21ldHJ5X3ZpZGVvIiwidmlkZW8iLCJlcGlyYl92aWRlbyJdLCJpZCI6ODIsImxvZ2luIjoiYWx0dXNfbGdjc18xIiwibWlzc2lvbl9pZCI6NjkyfQ.JNp2MaFjdUgoYBiPNjgWix72smFRzryZrGi7a42nQ5bCQh_1TsL_UyG2UxKuRvbLjYd9bVYZ7IZHXxdB5CxxKg");
    }
    
}

