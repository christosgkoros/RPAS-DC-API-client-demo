package org.cgoro.rpas.dc.demo.simulation.configuration;

import com.fasterxml.jackson.jaxrs.json.JacksonJsonProvider;
import io.swagger.api.*;
import io.swagger.model.TokenSuccess;
import org.apache.cxf.jaxrs.client.Client;
import org.apache.cxf.jaxrs.client.JAXRSClientFactory;
import org.apache.cxf.jaxrs.client.WebClient;
import org.apache.cxf.jaxrs.provider.FormEncodingProvider;
import org.apache.cxf.jaxrs.provider.MultipartProvider;
import org.apache.cxf.transports.http.configuration.HTTPClientPolicy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class ApiConfiguration {

    private String baseAddress;
    private String token;
    List providers;

    public ApiConfiguration(@Value(value = "${cxf.jaxrs.client.address}") String baseAddress,
                            @Value(value = "${mission.gs.username}") String username,
                            @Value(value = "${mission.gs.password}") String password) {
        this.baseAddress = baseAddress;
        providers = getProviders();
        ConfigApi api =  JAXRSClientFactory.create(baseAddress, ConfigApi.class, providers);
        TokenSuccess token = api.getMissionToken(username, password);
        System.out.println(token.toString());
        this.token = token.getJwt();
    }


    private List getProviders() {
        JacksonJsonProvider provider = new JacksonJsonProvider();
        MultipartProvider multipartProvider = new MultipartProvider();
        FormEncodingProvider formEncodingProvider = new FormEncodingProvider();
        List providers = new ArrayList();
        providers.add(provider);
        providers.add(multipartProvider);
        providers.add(formEncodingProvider);
        return providers;
    }

    @Bean
    ConfigApi configApi() {
        ConfigApi api =  JAXRSClientFactory.create(baseAddress, ConfigApi.class, providers);
        Client client = WebClient.client(api);
        client.header("Authorization", "Bearer " + token);
        return api;
    }

    @Bean
    FlightApi flightApi() {
        FlightApi api = JAXRSClientFactory.create(baseAddress, FlightApi.class, providers);
        Client client = WebClient.client(api);
        client.header("Authorization", "Bearer " + token);
        return api;
    }

    @Bean
    FlightApi flightPositionApi() {
        FlightApi api = JAXRSClientFactory.create(baseAddress, FlightApi.class, providers);
        Client client = WebClient.client(api);
        client.header("Authorization", "Bearer " + token);
        HTTPClientPolicy clientConfig = WebClient.getConfig(api).getHttpConduit().getClient();
        clientConfig.setReceiveTimeout(1000);
        return api;
    }

    @Bean
    ReportsApi reportsApi() {
        ReportsApi api =  JAXRSClientFactory.create(baseAddress, ReportsApi.class, providers);
        Client client = WebClient.client(api);
        client.header("Authorization", "Bearer " + token);
        return api;
    }

    @Bean
    public SensorsApi sensorsApi() {
        SensorsApi api = JAXRSClientFactory.create(baseAddress, SensorsApi.class, providers);
        Client client = WebClient.client(api);
        client.header("Authorization", "Bearer " + token);
        HTTPClientPolicy clientConfig = WebClient.getConfig(api).getHttpConduit().getClient();
        clientConfig.setReceiveTimeout(1000);
        return api;
    }

    @Bean
    public SensorsApi sensorsMeasurementApi() {
        SensorsApi api = JAXRSClientFactory.create(baseAddress, SensorsApi.class, providers);
        Client client = WebClient.client(api);
        client.header("Authorization", "Bearer " + token);
        return api;
    }


    @Bean
    StatusApi statusApi() {
        StatusApi api = JAXRSClientFactory.create(baseAddress, StatusApi.class, providers);
        Client client = WebClient.client(api);
        client.header("Authorization", "Bearer " + token);
        return api;
    }

}
