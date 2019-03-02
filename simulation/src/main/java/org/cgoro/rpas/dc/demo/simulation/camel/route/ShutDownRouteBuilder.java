package org.cgoro.rpas.dc.demo.simulation.camel.route;

import org.apache.camel.spring.SpringRouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class ShutDownRouteBuilder extends SpringRouteBuilder {

    @Override
    public void configure() throws Exception {
        from("direct://"+ Routes.SHUTDOWN)
                .routeId(Routes.SHUTDOWN)
                .setBody(constant("${camelContext.stop()}"))
                .to("controlbus:language:simple?async=true");
    }
}
