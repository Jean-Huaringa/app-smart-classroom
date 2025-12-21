package com.zisco.app.smart.classroom.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("classrooms")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Classroom {

    @Id
    private Long id;

    @Column("campus_id")
    private Long campusId;

    @Column("class_code")
    private String classCode;

    private String description;

    private Integer capacity;

    private String floor;

    @Column("is_enabled")
    private Boolean isEnabled;

    @Column("is_deleted")
    private Boolean isDeleted;

    @Column("created_at")
    private LocalDateTime createdAt;

    @Column("updated_at")
    private LocalDateTime updatedAt;
}
