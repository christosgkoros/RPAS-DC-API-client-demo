package org.cgoro.rpas.dc.demo.simulation;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.api.ConfigApi;
import io.swagger.api.StatusApi;
import io.swagger.model.*;
import org.apache.cxf.helpers.IOUtils;
import org.apache.cxf.jaxrs.client.WebClient;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.ContentDisposition;
import org.apache.cxf.jaxrs.ext.multipart.MultipartBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

@org.springframework.stereotype.Controller
public class Controller {

    @Autowired
    private ConfigApi configApi;

    @Autowired
    private StatusApi statusApi;

    @Value(value = "${cxf.jaxrs.client.address}")
    String baseAddress;

    @GetMapping(value = "/missionInfo")
    public ResponseEntity missionInfo() {
        MissionInfo info;
        try {
            info = configApi.getMissionInfo();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
        return ResponseEntity.ok(info);
    }

    @GetMapping(value = "/dcstreamstatus")
    public ResponseEntity dcstreamstatus() {
        DCStreamStatus dcStreamStatus;
        try {
            dcStreamStatus = statusApi.getDCStreamStatus();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
        return ResponseEntity.ok(dcStreamStatus);
    }

    @GetMapping(value = "/sendReport")
    public ResponseEntity sendReport() throws IOException {

        ObjectMapper objectMapper = new ObjectMapper();
        ShipEmissionsReport shipemissionsReport = new ShipEmissionsReport()
                .comment("F/B HELLENIC SPIRIT")
                .dateTimeOfObs(TimeUnit.SECONDS.toMicros(Instant.now().getEpochSecond()) + TimeUnit.NANOSECONDS.toMicros(Instant.now().getNano()))
                .noxEmission(2.34f)
                .noxMeasurementUncertainty(0.2f)
                .numberOfMeasurements(5951)
                .observationLongitude(38.3569f)
                .observationLatitude(21.4804f)
                .positionInSeca(true)
                .positionInPort(false)
                .qualityScore(9.36f)
                .sulphurMeasurementUncertainty(0.2f)
                .sulphurPercentage(0.12f)
                .vesselInformation(new ShipEmissionsReportVesselInformation()
                        .callsign("callsign")
                        .flag("GR")
                        .imo(1)
                        .mmsi(2)
                        .name("F/B HELLENIC SPIRIT")
                ).gasMeasurements(new ShipEmissionsReportGasMeasurements()
                        .co2(new ConcentrationDesc().value(BigDecimal.valueOf(674.651037692)).accuracy(BigDecimal.valueOf(0.2)))
                        .NO(new ConcentrationDesc().value(BigDecimal.valueOf(0.00598535623765)).accuracy(BigDecimal.valueOf(0.2)))
                        .so2(new ConcentrationDesc().value(BigDecimal.valueOf(0.00182563852401)).accuracy(BigDecimal.valueOf(0.2)))
                        .no2(new ConcentrationDesc().value(BigDecimal.valueOf(0.00648813827924)).accuracy(BigDecimal.valueOf(0.2)))
                );
        org.apache.cxf.jaxrs.ext.multipart.Attachment pdfReport = new Attachment("pdf_file", "application/pdf", this.getClass().getResourceAsStream("/git-cheatsheet-EN-white.pdf"));
        List<Attachment> attachmentList = new LinkedList<>();
        ContentDisposition cd2 = new ContentDisposition("attachment;filename=git-cheatsheet-EN-white.pdf");
        attachmentList.add(new Attachment("shipemissions_report", MediaType.APPLICATION_JSON, objectMapper.writeValueAsString(shipemissionsReport)));
        attachmentList.add(pdfReport);
        MultipartBody body = new MultipartBody(attachmentList, true);
        System.out.println(shipemissionsReport.toString());
        try {

            WebClient client = WebClient.create( baseAddress + "/reports/shipemissions");
            client.type("multipart/form-data");
            ContentDisposition cd = new ContentDisposition("attachment;filename=git-cheatsheet-EN-white.pdf");
            Response response = client.post(body);
            return ResponseEntity.ok("success: " + IOUtils.toString((InputStream) response.getEntity(), StandardCharsets.UTF_8.name()));
        } catch (JsonProcessingException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("JSON processing exception");
        } catch (WebApplicationException e) {
            String theString = IOUtils.toString((InputStream) e.getResponse().getEntity(), StandardCharsets.UTF_8.name());
            return ResponseEntity.status(HttpStatus.OK).body("failure: " + theString);
        }
    }
}
