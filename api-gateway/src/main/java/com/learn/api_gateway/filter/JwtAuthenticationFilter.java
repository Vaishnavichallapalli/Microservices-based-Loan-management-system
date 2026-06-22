package com.learn.api_gateway.filter;



import org.springframework.cloud.gateway.filter.*;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import com.learn.api_gateway.security.JwtUtil;

import reactor.core.publisher.Mono;

@Component
public class JwtAuthenticationFilter
        implements GlobalFilter, Ordered {

    private final JwtUtil jwtUtil;

    public JwtAuthenticationFilter(JwtUtil jwtUtil) {
		this.jwtUtil = jwtUtil;
	}

	@Override
    public Mono<Void> filter(ServerWebExchange exchange,GatewayFilterChain chain) {

        String path = exchange.getRequest()
                        	.getURI()
                        	.getPath();

        if (path.startsWith("/auth")) {
            return chain.filter(exchange);
        }

        String header = exchange.getRequest()
                        .getHeaders()
                        .getFirst("Authorization");

        if (header == null || !header.startsWith("Bearer ")) {

            exchange.getResponse() .setStatusCode( HttpStatus.UNAUTHORIZED);

            return exchange.getResponse() .setComplete();
        }

        String token = header.substring(7);

        if (!jwtUtil.validateToken(token)) {

            exchange.getResponse()
                    .setStatusCode(HttpStatus.UNAUTHORIZED);

            return exchange.getResponse().setComplete();
        }

        String role =jwtUtil.getRole(token);

        ServerWebExchange mutatedExchange = exchange.mutate()
                .request(exchange.getRequest()
                        .mutate()
                        .header("X-ROLE", role)
                        .build())
                .build();

        return chain.filter(mutatedExchange);
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
