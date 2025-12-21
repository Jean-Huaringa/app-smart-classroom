package com.zisco.app.smart.classroom.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("campuses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Campus {

    @Id
    private Long id;

    @Column("institution_id")
    private Long institutionId;

    private String name;

    private String address;

    private Double latitude;

    private Double longitude;

    @Column("is_enabled")
    private Boolean isEnabled;

    @Column("is_deleted")
    private Boolean isDeleted;

    @Column("created_at")
    private LocalDateTime createdAt;

    @Column("updated_at")
    private LocalDateTime updatedAt;
}
