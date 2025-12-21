package com.zisco.app.smart.classroom.repository;

import com.zisco.app.smart.classroom.model.User;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface UserRepository extends R2dbcRepository<User, Long> {

    @Query("""
           SELECT *
           FROM users
           WHERE (id = :id OR firebase_uid = :firebaseUid)
           AND is_deleted = false
           """)
    Mono<User> getById(
            @Param("id") Long id,
            @Param("firebaseUid") String firebaseUid
    );

    @Query("""
           SELECT *
           FROM users
           WHERE code = :code
           AND password = :password
           AND is_deleted = false
           """)
    Mono<User> getByCodeAndPassword(
            @Param("code") String code,
            @Param("password") String password
    );

    @Query("""
           SELECT *
           FROM users
           WHERE code = :code
           AND is_deleted = false
           """)
    Mono<User> getByCode(
            @Param("code") String code
    );

    @Query("""
            SELECT
                 u.*,
                 COUNT(r.id) AS reservation_count
             FROM users u
             LEFT JOIN reservations r
                 ON r.user_id = u.id
                 AND r.is_deleted = false
                 AND (:status_id IS NULL OR r.status_id = :status_id)
             WHERE u.is_deleted = false
             AND (:name IS NULL OR LOWER(u.name) LIKE LOWER(CONCAT('%', :name, '%')))
             AND (:isEnabled IS NULL OR u.is_enabled = :isEnabled)
             GROUP BY u.id
             ORDER BY u.created_at
             LIMIT :size OFFSET :offset;
           """)
    Flux<User> findByPaginated(
            @Param("status_id") Long statusId,
            @Param("name") String name,
            @Param("isEnabled") Boolean isEnabled,
            @Param("size") Integer size,
            @Param("offset") Integer offset);

    @Query("""
            SELECT
                 u.*,
                 COUNT(r.id) AS reservation_count
             FROM users u
             LEFT JOIN reservations r
                 ON r.user_id = u.id
                 AND r.is_deleted = false
                 AND (:status_id IS NULL OR r.status_id = :status_id)
             WHERE u.is_deleted = false
             AND (:name IS NULL OR LOWER(u.name) LIKE LOWER(CONCAT('%', :name, '%')))
             AND (:isEnabled IS NULL OR u.is_enabled = :isEnabled)
           """)
    Mono<Long> countByFilters(
            @Param("status_id") Long statusId,
            @Param("name") String name,
            @Param("isEnabled") Boolean isEnabled
    );
}
