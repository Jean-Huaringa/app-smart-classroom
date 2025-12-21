package com.zisco.app.smart.classroom.router;

import com.zisco.app.smart.classroom.handler.AppHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class AppRouter {
    private static final String BASE_PATH = "/api/app";

    @Bean
    public RouterFunction<ServerResponse> appRoutes(AppHandler handler) {
        return RouterFunctions.route()
                .path(BASE_PATH, builder -> builder
                        .GET("", handler::getByAll)
                ).build();
    }
}
