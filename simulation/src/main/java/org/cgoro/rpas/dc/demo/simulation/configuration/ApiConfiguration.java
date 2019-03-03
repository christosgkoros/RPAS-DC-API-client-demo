package org.cgoro.rpas.dc.demo.simulation.configuration;

import com.fasterxml.jackson.jaxrs.base.ProviderBase;
import com.fasterxml.jackson.jaxrs.json.JacksonJsonProvider;
import io.swagger.api.*;
import io.swagger.model.TokenSuccess;
import org.apache.camel.component.cxf.jaxrs.CxfRsEndpoint;
import org.apache.cxf.jaxrs.AbstractJAXRSFactoryBean;
import org.apache.cxf.jaxrs.client.Client;
import org.apache.cxf.jaxrs.client.JAXRSClientFactory;
import org.apache.cxf.jaxrs.client.JAXRSClientFactoryBean;
import org.apache.cxf.jaxrs.client.WebClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import javax.ws.rs.core.HttpHeaders;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Profile({"!test"})
@Configuration
public class ApiConfiguration {

    private static final String BEARER = "Bearer ";
    private String baseAddress;
    private String token;
    private List providers;
    private Map<String, String> headers;

    public ApiConfiguration(@Value(value = "${cxf.jaxrs.client.address}") String baseAddress,
                            @Value(value = "${mission.gs.username}") String username,
                            @Value(value = "${mission.gs.password}") String password) {
        this.baseAddress = baseAddress;
        this.providers = getApiProviders();
        ConfigApi api =  JAXRSClientFactory.create(baseAddress, ConfigApi.class, providers);
        TokenSuccess tokenSuccess = api.getMissionToken(username, password);
        this.token = tokenSuccess.getJwt();
        this.headers = new HashMap<>();
        this.headers.put(HttpHeaders.AUTHORIZATION, BEARER + this.token);
    }

    @Bean
    String apiToken() {
        return this.token;
    }


    private List<ProviderBase> getApiProviders() {
        List<ProviderBase> apiProviders = new ArrayList<>();
        apiProviders.add(new JacksonJsonProvider());
        return(apiProviders);
    }

    @Bean
    ConfigApi configApi() {
        ConfigApi api =  JAXRSClientFactory.create(baseAddress, ConfigApi.class, providers);
        Client client = WebClient.client(api);
        client.header(HttpHeaders.AUTHORIZATION, BEARER + token);
        return api;
    }

    @Bean(value = "configEndpoint")
    public AbstractJAXRSFactoryBean configEndpoint() {
        CxfRsEndpoint endpoint = new CxfRsEndpoint();
        endpoint.setEndpointUriIfNotSpecified("configEndpoint");
        JAXRSClientFactoryBean factoryBean = endpoint.createJAXRSClientFactoryBean(baseAddress);
        factoryBean.setServiceClass(ConfigApi.class);
        factoryBean.setProviders(providers);
        factoryBean.setHeaders(headers);
        return factoryBean;
    }

    @Bean(value = "flightEndpoint")
    public AbstractJAXRSFactoryBean flightEndpoint() {
        CxfRsEndpoint endpoint = new CxfRsEndpoint();
        endpoint.setEndpointUriIfNotSpecified("flightEndpoint");
        JAXRSClientFactoryBean factoryBean = endpoint.createJAXRSClientFactoryBean(baseAddress);
        factoryBean.setServiceClass(FlightApi.class);
        factoryBean.setProviders(providers);
        factoryBean.setHeaders(headers);
        return factoryBean;
    }

    @Bean(value = "reportsEndpoint")
    public AbstractJAXRSFactoryBean reportsEndpoint() {
        CxfRsEndpoint endpoint = new CxfRsEndpoint();
        endpoint.setEndpointUriIfNotSpecified("reportsEndpoint");
        JAXRSClientFactoryBean factoryBean = endpoint.createJAXRSClientFactoryBean(baseAddress);
        factoryBean.setServiceClass(ReportsApi.class);
        factoryBean.setProviders(providers);
        factoryBean.setHeaders(headers);
        return factoryBean;
    }

    @Bean(value = "sensorsEndpoint")
    public AbstractJAXRSFactoryBean sensorsEndpoint() {
        CxfRsEndpoint endpoint = new CxfRsEndpoint();
        endpoint.setEndpointUriIfNotSpecified("sensorsEndpoint");
        JAXRSClientFactoryBean factoryBean = endpoint.createJAXRSClientFactoryBean(baseAddress);
        factoryBean.setServiceClass(SensorsApi.class);
        factoryBean.setProviders(providers);
        factoryBean.setHeaders(headers);
        return factoryBean;
    }


    @Bean
    StatusApi statusApi() {
        StatusApi api = JAXRSClientFactory.create(baseAddress, StatusApi.class, providers);
        Client client = WebClient.client(api);
        client.header(HttpHeaders.AUTHORIZATION, BEARER + token);
        return api;
    }

    @Bean(value = "statusEndpoint")
    public AbstractJAXRSFactoryBean statusEndpoint() {
        CxfRsEndpoint endpoint = new CxfRsEndpoint();
        endpoint.setEndpointUriIfNotSpecified("statusEndpoint");
        JAXRSClientFactoryBean factoryBean = endpoint.createJAXRSClientFactoryBean(baseAddress);
        factoryBean.setServiceClass(StatusApi.class);
        factoryBean.setProviders(providers);
        factoryBean.setHeaders(headers);
        return factoryBean;
    }

}
