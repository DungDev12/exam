package com.app.gateway.filter;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Slf4j
@Component
public class GlobalFilterGatewayFilterFactory extends AbstractGatewayFilterFactory<GlobalFilterGatewayFilterFactory.Config> {

    @Override
    public GatewayFilter apply(Config config) {
        return ((exchange, chain) -> {
            var request = exchange.getRequest();
            HttpMethod method = request.getMethod();
            String uri = request.getURI().toString();
            Instant now = Instant.now();
            log.info("Global Filter: [{}]-[{}]:{}", method, uri, now);
            return chain.filter(exchange);
        });
    }

    public static class Config {
    }

    public GlobalFilterGatewayFilterFactory(
    ) {
        super(Config.class);
    }


}
