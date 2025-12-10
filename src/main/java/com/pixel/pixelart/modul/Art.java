package com.pixel.pixelart.modul;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Entity
@Builder
@ToString
@AllArgsConstructor
@Table(name = "arts")
@RequiredArgsConstructor
public class Art {
    @Id
    private UUID id;

    @ManyToOne
    private User user;

    private String title;

    @JdbcTypeCode(SqlTypes.JSON)
    private int[][] pixels;

    private int height;

    private int width;

    private boolean isPublic;

    private Instant createdAt;

    private Instant updatedAt;

    @PrePersist
    private void prePersist() {
        id = UUID.randomUUID();
        pixels = new int[height][width];
        createdAt = updatedAt = Instant.now();
    }

    @PreUpdate
    private void preUpdate() {
        updatedAt = Instant.now();
    }
}
