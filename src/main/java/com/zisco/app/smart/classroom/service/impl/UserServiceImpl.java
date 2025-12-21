package com.zisco.app.smart.classroom.service.impl;

import com.zisco.app.smart.classroom.common.PaginatedResponse;
import com.zisco.app.smart.classroom.dto.request.UserRequest;
import com.zisco.app.smart.classroom.dto.response.UserResponse;
import com.zisco.app.smart.classroom.mapper.UserMapper;
import com.zisco.app.smart.classroom.model.User;
import com.zisco.app.smart.classroom.repository.UserRepository;
import com.zisco.app.smart.classroom.service.UserService;
import com.zisco.app.smart.classroom.validator.UserValidatorService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository repository;
    private final UserMapper mapper;
    private final UserValidatorService validator;


    @Override
    public Mono<PaginatedResponse<UserResponse>> getByPaginated(Long statusId, String name, String isEnabled, Integer size, Integer page) {

        Boolean enabled = validator.parseBoolean(isEnabled);
        int offset = page * size;

        Mono<List<UserResponse>> data = repository.findByPaginated(
                        statusId,
                        name,
                        enabled,
                        size,
                        offset
                )
                .map(mapper::toResponse)
                .collectList();

        Mono<Long> total = repository.countByFilters(
                statusId,
                name,
                enabled
        );

        return validator.zipToPaginated(data, total, page, size);


    }

    @Override
    public Mono<UserResponse> getById(Long id, String firebaseUid) {
        return validator.findByIdOrError(id, firebaseUid)
                .map(mapper::toResponse);
    }

    @Override
    public Mono<UserResponse> getByCodeAndPassword(String code, String password) {
        return validator.findByCodeAndPasswordOrError(code, password)
                .map(mapper::toResponse);
    }

    @Override
    public Mono<UserResponse> add(UserRequest request) {
        User entity = mapper.toEntity(request);
        entity.setIsEnabled(true);
        entity.setIsDeleted(false);

        return validator.validateData(entity)
                .then(validator.validateUnique(request.email()))
                .then( // Falta revisar esto
                        repository.save(entity)
                                .map(mapper::toResponse)
                );
    }

    @Override
    public Mono<UserResponse> updateDisableById(Long id, String firebaseUid) {
        return validator.findByIdOrError(id, firebaseUid)
                .flatMap(user -> {
                    user.setIsEnabled(!user.getIsEnabled());
                    user.setUpdatedAt(LocalDateTime.now());
                    return repository.save(user);
                })
                .map(mapper::toResponse);
    }

    @Override
    public Mono<UserResponse> updateById(UserRequest request) {
        return validator.findByIdOrError(request.id(), request.firebaseUid())
                .flatMap(existing -> {

                    if (!existing.getEmail().equals(request.email())) {
                        return validator.validateUnique(request.email()).thenReturn(existing);
                    }

                    return Mono.just(existing);
                })
                .flatMap(existingUser -> {
                    mapper.updateEntityFromRequest(request, existingUser);
                    existingUser.setUpdatedAt(LocalDateTime.now());
                    return repository.save(existingUser)
                            .map(mapper::toResponse);
                });
    }

    @Override
    public Mono<Boolean> deleteById(Long id, String firebaseUid) {
        return validator.findByIdOrError(id, firebaseUid)
                .flatMap(user -> {
                    user.setIsDeleted(true);
                    user.setUpdatedAt(LocalDateTime.now());
                    return repository.save(user).thenReturn(true);
                });
    }
}
