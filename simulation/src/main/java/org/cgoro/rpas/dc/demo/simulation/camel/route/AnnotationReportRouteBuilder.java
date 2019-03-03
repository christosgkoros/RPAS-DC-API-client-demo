package org.cgoro.rpas.dc.demo.simulation.camel.route;

import io.swagger.api.ReportsApi;
import io.swagger.model.AnnotationReport;
import io.swagger.model.AnnotationReportProperties;
import org.apache.camel.Exchange;
import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.camel.spring.SpringRouteBuilder;
import org.cgoro.rpas.dc.demo.simulation.common.Util;
import org.springframework.beans.factory.annotation.Value;

//@Component
public class AnnotationReportRouteBuilder extends SpringRouteBuilder {


    @Value(value = "${mission.report.annotations.emission.cron}")
    private String reportAnnotationInterval;
    @Value(value = "${mission.autostart}")
    private boolean missionAutoStartup;

    @Override
    public void configure() throws Exception {

        from("timer://" + Routes.ANNOTATION_REPORT + "?fixedRate=true&delay=" + reportAnnotationInterval +"&period=" + reportAnnotationInterval)
                .autoStartup(missionAutoStartup)
                .routeId(Routes.ANNOTATION_REPORT)
                .process(AnnotationReportRouteBuilder::transform)
                .setHeader(CxfConstants.OPERATION_NAME, constant(ReportsApi.methods.reportsAnnotationPost.value))
                .setHeader(CxfConstants.CAMEL_CXF_RS_USING_HTTP_API, constant(Boolean.FALSE))
                .to("cxfrs:bean:reportsEndpoint");

    }

    private static void transform(Exchange exchange) {
        AnnotationReport annotationReport = new AnnotationReport()
                .type(AnnotationReport.TypeEnum.FEATURE)
                //TODO: geometry should be a GEOJSON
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
