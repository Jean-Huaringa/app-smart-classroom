package com.zisco.app.smart.classroom.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;


@Table("reservations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {

    @Id
    private Long id;

    @Column("classroom_id")
    private Long classroomId;

    @Column("user_id")
    private Long userId;

    private LocalDate day;

    @Column("start_time")
    private LocalTime startTime;

    @Column("end_time")
    private LocalTime endTime;

    private String purpose;

    @Column("verification_code")
    private String verificationCode;

    @Column("status_id")
    private Long statusId;

    @Column("is_enabled")
    private Boolean isEnabled;

    @Column("is_deleted")
    private Boolean isDeleted;

    @Column("created_at")
    private LocalDateTime createdAt;

    @Column("updated_at")
    private LocalDateTime updatedAt;
}
