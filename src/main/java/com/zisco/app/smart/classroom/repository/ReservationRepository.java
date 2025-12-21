package com.zisco.app.smart.classroom.repository;

import com.zisco.app.smart.classroom.model.Reservation;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;

@Repository
public interface ReservationRepository extends R2dbcRepository<Reservation, Long> {

    @Query("""
           SELECT DISTINCT r.*, cl.class_code
           FROM reservations r
           JOIN classrooms cl
             ON cl.id = r.classroom_id
             AND cl.is_deleted = false
           WHERE r.is_deleted = false
             AND (:userId IS NULL OR r.user_id = :userId)
             AND (:statusId IS NULL OR r.status_id = :statusId)
             AND (:day IS NULL OR r.day = :day)
             AND (:dayFuture IS NULL OR r.day > :dayFuture)
           ORDER BY r.created_at;
           """)
    Flux<Reservation> getAll(
            @Param("userId") Long userId,
            @Param("statusId") Long statusId,
            @Param("day") LocalDate day,
            @Param("dayFuture") LocalDate dayFuture
    );

    @Query("""
           SELECT *
           FROM reservations
           WHERE id = :id
           AND is_deleted = false
           """)
    Mono<Reservation> getById(@Param("id") Long id);

}
