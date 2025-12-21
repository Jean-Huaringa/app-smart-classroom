package com.zisco.app.smart.classroom.repository;

import com.zisco.app.smart.classroom.model.Classroom;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;

@Repository
public interface ClassroomRepository extends R2dbcRepository<Classroom, Long> {

    @Query("""
        SELECT
            cl.*
        FROM classrooms cl
        JOIN campuses cp
            ON cp.id = cl.campus_id
            AND cp.is_deleted = false
        JOIN institutions i
            ON i.id = cp.institution_id
            AND i.is_deleted = false
        JOIN classroom_apps ca
            ON ca.classroom_id = cl.id
            AND ca.is_deleted = false
        JOIN apps a
            ON a.id = ca.app_id
            AND a.is_deleted = false
        LEFT JOIN schedule s
            ON s.classroom_id = cl.id
            AND s.is_deleted = false
        WHERE cl.is_deleted = false
            AND cl.is_enabled = true
            AND cp.id = :campusId
            AND (:appId IS NULL OR a.id = :appId)
            AND (:day IS NULL OR s.day = :day)
        GROUP BY cl.id
        ORDER BY cl.created_at
    """)
    Flux<Classroom> getAll(
            @Param("campusId") Long campusId,
            @Param("appId") Long appId,
            @Param("day") LocalDate day
    );


    @Query("""
           SELECT *
           FROM classrooms
           WHERE id = :id
           AND is_deleted = false
           """)
    Mono<Classroom> getById(@Param("id") Long id);
}
