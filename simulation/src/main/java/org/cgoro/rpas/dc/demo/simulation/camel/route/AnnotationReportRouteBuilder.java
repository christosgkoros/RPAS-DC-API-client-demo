package org.cgoro.rpas.dc.demo.simulation.camel.route;

import io.swagger.api.ReportsApi;
import io.swagger.api.SensorsApi;
import io.swagger.model.AnnotationReport;
import io.swagger.model.AnnotationReportProperties;
import org.apache.camel.Exchange;
import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.camel.spring.SpringRouteBuilder;
import org.cgoro.rpas.dc.demo.simulation.common.Util;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.concurrent.TimeUnit;

@Component
public class AnnotationReportRouteBuilder extends SpringRouteBuilder {


    @Value(value = "${mission.report.annotations.emission.cron}")
    private String reportAnnotationCron;

    @Override
    public void configure() throws Exception {

        from("quartz://reportAnnotationPoller?cron=" + reportAnnotationCron)
                .process(AnnotationReportRouteBuilder::transform)
                .setHeader(CxfConstants.OPERATION_NAME, constant(ReportsApi.methods.reportsAnnotationPost.value))
                .setHeader(CxfConstants.CAMEL_CXF_RS_USING_HTTP_API, constant(Boolean.FALSE))
                .to("cxfrs:bean:reportsEndpoint");

    }

    private static void transform(Exchange exchange) {
        AnnotationReport annotationReport = new AnnotationReport()
                .type(AnnotationReport.TypeEnum.FEATURE)
                .geometry("")
                .properties(new AnnotationReportProperties().id("EloPolygon")
                        .timestamp(Util.getMicroTimestamp())
                        .label("polystring")
                        .extraData("")
                        .comment("comment")
                );
        exchange.getOut().setBody(annotationReport);
    }
}
