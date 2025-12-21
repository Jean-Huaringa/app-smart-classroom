package com.zisco.app.smart.classroom.service;

import com.zisco.app.smart.classroom.common.PaginatedResponse;
import com.zisco.app.smart.classroom.dto.request.AppRequest;
import com.zisco.app.smart.classroom.dto.response.AppResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AppService {
    Flux<AppResponse> getByAll(
            Long campusId
    );

}
