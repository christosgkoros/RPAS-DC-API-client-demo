package org.cgoro.rpas.dc.demo.simulation.camel.route;

import io.swagger.api.SensorsApi;
import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.camel.spring.SpringRouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class GasMeasurementsRouteBuilder extends SpringRouteBuilder {

    @Override
    public void configure() throws Exception {

        from("direct://"+ Routes.GAS_MEASUREMENT)
                .routeId(Routes.GAS_MEASUREMENT)
                .to("gasMeasurementTransformProcessor")
                .setHeader(CxfConstants.OPERATION_NAME, constant(SensorsApi.methods.pushGasMeasurements.value))
                .setHeader(CxfConstants.CAMEL_CXF_RS_USING_HTTP_API, constant(Boolean.FALSE))
                .setHeader(CxfConstants.CAMEL_CXF_RS_THROW_EXCEPTION_ON_FAILURE, constant(Boolean.FALSE))
                .wireTap("cxfrs:bean:sensorsEndpoint?loggingFeatureEnabled=true&synchronous=false")
                .log("measurement ${header.correlationId}") ;
    }
}
