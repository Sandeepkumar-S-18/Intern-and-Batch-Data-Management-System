package com.idms.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "batches")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Batch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    private LocalDate endDate;

    // One batch can have many interns
    @OneToMany(mappedBy = "batch", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Intern> interns = new ArrayList<>();

    @PrePersist
    public void calculateEndDate() {
        if (this.startDate != null && this.endDate == null) {
            this.endDate = this.startDate.plus(6, ChronoUnit.MONTHS);
        }
    }

    public int getTotalInterns() {
        return (interns != null) ? interns.size() : 0;
    }
}
