package com.zisco.app.smart.classroom.repository;

import com.zisco.app.smart.classroom.model.App;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface AppRepository extends R2dbcRepository<App, Long> {

    @Query("""
           SELECT DISTINCT a.*
           FROM apps a
           JOIN classroom_apps ca
               ON ca.app_id = a.id
               AND ca.is_deleted = false
           JOIN classrooms cl
               ON cl.id = ca.classroom_id
               AND cl.is_deleted = false
           JOIN campuses cp
               ON cp.id = cl.campus_id
               AND cp.is_deleted = false
           JOIN institutions i
               ON i.id = cp.institution_id
               AND i.is_deleted = false
           WHERE a.is_deleted = false
           AND cp.id = :campusId
           AND a.is_enabled = true
           """)
    Flux<App> getAll(
            @Param("campusId") Long campusId
    );
}
