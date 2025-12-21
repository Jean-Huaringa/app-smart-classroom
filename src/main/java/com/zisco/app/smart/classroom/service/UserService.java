package com.zisco.app.smart.classroom.service;

import com.zisco.app.smart.classroom.common.PaginatedResponse;
import com.zisco.app.smart.classroom.dto.request.UserRequest;
import com.zisco.app.smart.classroom.dto.response.UserResponse;
import reactor.core.publisher.Mono;

public interface UserService {

    Mono<PaginatedResponse<UserResponse>> getByPaginated(
            Long statusId,
            String name,
            String isEnabled,
            Integer size,
            Integer page
    );

    Mono<UserResponse> getByCodeAndPassword(String code, String password);

    Mono<UserResponse> getById(Long id, String firebaseUid);

    Mono<UserResponse> add(UserRequest request);

    Mono<UserResponse> updateDisableById(Long id, String firebaseUid);

    Mono<UserResponse> updateById(UserRequest request);

    Mono<Boolean> deleteById(Long id, String firebaseUid);
}
