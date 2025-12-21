package com.zisco.app.smart.classroom.service.impl;

import com.zisco.app.smart.classroom.common.PaginatedResponse;
import com.zisco.app.smart.classroom.dto.request.AppRequest;
import com.zisco.app.smart.classroom.dto.response.AppResponse;
import com.zisco.app.smart.classroom.mapper.AppMapper;
import com.zisco.app.smart.classroom.model.App;
import com.zisco.app.smart.classroom.repository.AppRepository;
import com.zisco.app.smart.classroom.service.AppService;
import com.zisco.app.smart.classroom.validator.AppValidatorService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class AppServiceImpl implements AppService {

    private final AppRepository repository;
    private final AppMapper mapper;
    private final AppValidatorService validator;

    @Override
    public Flux<AppResponse> getByAll(Long campusId) {
        return repository.getAll(campusId)
                .map(mapper::toResponse);
    }

}
