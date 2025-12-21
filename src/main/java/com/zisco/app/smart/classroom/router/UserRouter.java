package com.zisco.app.smart.classroom.router;

import com.zisco.app.smart.classroom.handler.UserHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class UserRouter {
    private static final String BASE_PATH = "/api/user";

    @Bean
    public RouterFunction<ServerResponse> userRoutes(UserHandler handler) {
        return RouterFunctions.route()
                .path(BASE_PATH, builder -> builder
                        .GET("/paginated", handler::getByPaginated)
                        .GET("/{id}", handler::getById)
                        .GET("", handler::getByCodeAndPassword)
                        .POST("", handler::add)
                        .PUT("", handler::updateById)
                        .PUT("/{id}", handler::updateDisableById)
                        .DELETE("/{id}", handler::deleteById)
                ).build();
    }
}
