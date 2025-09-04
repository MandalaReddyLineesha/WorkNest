package com.worknest.model;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "tasks")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Task {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String title;

    @Column(length=2000)
    private String description;

    private LocalDate startDate;
    private LocalDate dueDate;

    @OneToMany(mappedBy = "task")
    private List<TaskAssignment> assignments;

    @OneToMany(mappedBy = "task")
    private List<TaskComment> comments;
}
