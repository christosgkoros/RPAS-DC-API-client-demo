package io.swagger.api.impl;

import io.swagger.api.*;
import io.swagger.model.*;

import java.io.File;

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
public class ReportsApiServiceImpl implements ReportsApi {
    /**
     * Push a new \&quot;THETIS Ship Emissions Report\&quot; (sulphur and NOx report)
     *
     * For OP06/Lot2, in addition to sending continuous gas measurements (refer to /sensor/gasmeasurements), the provider shall send \&quot;Ship Emissions Reports\&quot; once per ship analyzed. This ship emissions report contains the sulphur percentage value in the fuel (%) and NOx emission (g/kWh). These consolidated values are calculated from the continuous measurements taken over the vessel plume. The reports shall be sent as soon as they are available during the mission. 
     *
     */

    public HttpSuccessAIS pushEmissionsReport(MultipartBody body) {

        return new HttpSuccessAIS().nbReceiveData(0).success(true);
    }

    public HttpSuccessAIS pushEmissionsReport(ShipEmissionsReport shipemissionsReport, Attachment pdfReportDetail) {
        return new HttpSuccessAIS().nbReceiveData(0).success(true);
    }

    /**
     * Push a new annotation report
     *
     * The objective of this web service is to provide means to the Service Provider to share in a generic way annotations (point, polygons etc..) with the end users. The annotations sent through this webservice are displayed at the level of the RPAS-DC web interface. The Service Provider shall use this web service to report on any object (point) or geographic area (polygon) of interest, such as OilSpills, Mobile Frequency Detection, areas of interest, target of interest, location, etc. The annotations, in addition to provide geometry, are timestamped and may include comments and/or additional data which can be appended depending on the type of annotation reported.  Each annotation has an \&quot;id\&quot;. The service providers can use this field to update previous annotations which have changed overtime by sending an annotation message with the same id. This will replace the previous annotation at the level of the RPAS-DC. 
     *
     */
    public HttpSuccessAIS reportsAnnotationPost(AnnotationReport annotationReport) {
        
        return new HttpSuccessAIS().nbReceiveData(0).success(true);
    }
    
}

