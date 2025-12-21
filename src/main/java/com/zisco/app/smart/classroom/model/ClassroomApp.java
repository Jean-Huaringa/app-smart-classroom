package com.zisco.app.smart.classroom.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("classroom_apps")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClassroomApp {

    @Id
    private Long id;

    @Column("classroom_id")
    private Long classroomId;

    @Column("app_id")
    private Long appId;

    @Column("is_enabled")
    private Boolean isEnabled;

    @Column("is_deleted")
    private Boolean isDeleted;

    @Column("created_at")
    private LocalDateTime createdAt;

    @Column("updated_at")
    private LocalDateTime updatedAt;
}
