package com.zisco.app.smart.classroom.repository;

import com.zisco.app.smart.classroom.model.Schedule;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface ScheduleRepository extends R2dbcRepository<Schedule, Long> {

    @Query(
            """
            SELECT *
            FROM schedule
            WHERE is_enabled = true
              AND is_deleted = false
              AND classroom_id = :classroomId
            """)
    Flux<Schedule> getByClassroomId(
            Long classroomId
    );

    @Query(
            """
            SELECT *
            FROM schedule
            WHERE is_enabled = true
              AND is_deleted = false
              AND id = :id
            """)
    Mono<Schedule> getById(Long id);
}
