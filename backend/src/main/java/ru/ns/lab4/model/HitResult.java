package ru.ns.lab4.model;

import java.time.Instant;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "hit_results")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HitResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double x;
    private double y;
    private int r;

    private boolean hit;

    @Column(name = "creation_time", nullable = false, updatable = false)
    private Instant creationTime = Instant.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}
