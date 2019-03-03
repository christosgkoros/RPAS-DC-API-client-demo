package org.cgoro.rpas.dc.demo.simulation.camel.rest;

import io.swagger.api.ConfigApi;
import io.swagger.api.StatusApi;
import io.swagger.model.DCStreamStatus;
import io.swagger.model.MissionInfo;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.component.cxf.common.message.CxfConstants;
import org.apache.camel.model.rest.RestBindingMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import java.net.InetAddress;

@Component
public class RestApi extends RouteBuilder {

    @Autowired
    private Environment env;

    @Override
    public void configure() throws Exception {
        restConfiguration()
                .component("servlet")
                .apiContextPath("/swagger") //swagger endpoint path
                .apiContextRouteId("swagger")
                .contextPath("/api")
                .apiProperty("api.title", env.getProperty("info.app.name"))
                .apiProperty("api.version", env.getProperty("info.app.version"))
                .apiProperty("api.description", env.getProperty("info.app.description"))
                .apiProperty("cors", "true")
                .host(InetAddress.getLocalHost().getHostName())
                .dataFormatProperty("prettyPrint", "true")
                .port(Integer.valueOf(env.getProperty("server.port")))
                .bindingMode(RestBindingMode.json);

        rest("/config").description("Configuration service")
                .get("/missionInfo").description("Get mission info from RPAS DC")
                    .produces(MediaType.APPLICATION_JSON_VALUE)
                    .outType(MissionInfo.class)
                    .responseMessage().code(200).message("The Mission Info").endResponseMessage()
                    .responseMessage().code(400).message("Bad request").endResponseMessage()
                    .responseMessage().code(403).message("Not Authorized").endResponseMessage()
                    .apiDocs(true)
                    .enableCORS(true)
                    .route().routeId("missionInfo")
                    .transform().simple("${null}")
                    .setHeader(CxfConstants.OPERATION_NAME, constant(ConfigApi.methods.getMissionInfo.value))
                    .setHeader(CxfConstants.CAMEL_CXF_RS_USING_HTTP_API, constant(Boolean.FALSE))
                    .to("cxfrs:bean:configEndpoint?performInvocation=true&synchronous=true&loggingFeatureEnabled=true")
                    .endRest();

        rest("/status").description("Status service")
                .get("/dcstreamstatus").description("Get the Senosr Streams status from RPAS DC").apiDocs(true)
                .produces(MediaType.APPLICATION_JSON_VALUE)
                .outType(DCStreamStatus.class)
                .responseMessage().code(200).message("The DC streams status").endResponseMessage()
                .responseMessage().code(400).message("Bad request").endResponseMessage()
                .responseMessage().code(403).message("Not Authorized").endResponseMessage()
                .apiDocs(true)
                .enableCORS(true)
                .route().routeId("dcstreamstatus")
                .transform().simple("${null}")
                .setHeader(CxfConstants.OPERATION_NAME, constant(StatusApi.methods.getDCStreamStatus.value))
                .setHeader(CxfConstants.CAMEL_CXF_RS_USING_HTTP_API, constant(Boolean.FALSE))
                .to("cxfrs:bean:statusEndpoint?performInvocation=true&synchronous=true&loggingFeatureEnabled=true")
                .endRest();
    }
}
