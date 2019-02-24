package io.swagger.api;

import io.swagger.model.AnnotationReport;
import java.io.File;
import io.swagger.model.HttpError;
import io.swagger.model.HttpSuccess;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import javax.ws.rs.*;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.MediaType;

import io.swagger.model.HttpSuccessAIS;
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
public interface ReportsApi  {

    /**
     * Push a new \&quot;THETIS Ship Emissions Report\&quot; (sulphur and NOx report)
     *
     * For OP06/Lot2, in addition to sending continuous gas measurements (refer to /sensor/gasmeasurements), the provider shall send \&quot;Ship Emissions Reports\&quot; once per ship analyzed. This ship emissions report contains the sulphur percentage value in the fuel (%) and NOx emission (g/kWh). These consolidated values are calculated from the continuous measurements taken over the vessel plume. The reports shall be sent as soon as they are available during the mission. 
     *
     */
    @POST
    @Path("/reports/shipemissions")
    @Consumes({ "multipart/form-data" })
    @Produces({ "application/json" })
    @ApiOperation(value = "Push a new \"THETIS Ship Emissions Report\" (sulphur and NOx report)", tags={  })
    @ApiResponses(value = { 
        @ApiResponse(code = 200, message = "Successful request. Body will contain a JSON with detail of ingest DataCenter ", response = HttpSuccess.class),
        @ApiResponse(code = 400, message = "Invalid JSON message, detail in response JSON", response = HttpError.class),
        @ApiResponse(code = 401, message = "Authentication error"),
        @ApiResponse(code = 403, message = "Expired Token (valid for 24h)/ Finished Mission") })
    //public HttpSuccess pushEmissionsReport(@Multipart(value = "shipemissions_report", type = MediaType.TEXT_PLAIN) String shipemissionsReport, @Multipart(value = "pdf_report", required = false) Attachment pdfReportDetail);
    public HttpSuccessAIS pushEmissionsReport(MultipartBody body);

    /**
     * Push a new annotation report
     *
     * The objective of this web service is to provide means to the Service Provider to share in a generic way annotations (point, polygons etc..) with the end users. The annotations sent through this webservice are displayed at the level of the RPAS-DC web interface. The Service Provider shall use this web service to report on any object (point) or geographic area (polygon) of interest, such as OilSpills, Mobile Frequency Detection, areas of interest, target of interest, location, etc. The annotations, in addition to provide geometry, are timestamped and may include comments and/or additional data which can be appended depending on the type of annotation reported.  Each annotation has an \&quot;id\&quot;. The service providers can use this field to update previous annotations which have changed overtime by sending an annotation message with the same id. This will replace the previous annotation at the level of the RPAS-DC. 
     *
     */
    @POST
    @Path("/reports/annotation")
    @Consumes({ "application/json" })
    @Produces({ "application/json" })
    @ApiOperation(value = "Push a new annotation report", tags={  })
    @ApiResponses(value = { 
        @ApiResponse(code = 200, message = "Successful request. Body will contain a JSON with detail of ingest DataCenter ", response = HttpSuccess.class),
        @ApiResponse(code = 400, message = "Invalid JSON message, detail in response JSON", response = HttpError.class),
        @ApiResponse(code = 401, message = "Authentication error"),
        @ApiResponse(code = 403, message = "Expired Token (valid for 24h)/ Finished Mission") })
    public HttpSuccessAIS reportsAnnotationPost(AnnotationReport annotationReport);

    public enum methods {
        pushEmissionsReport("pushEmissionsReport"),
        reportsAnnotationPost("reportsAnnotationPost");

        public String value;

        methods(String value) {
            this.value = value;
        }
    }
}

