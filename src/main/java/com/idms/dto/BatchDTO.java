package com.idms.dto;

import com.idms.entity.Batch;
import lombok.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BatchDTO {

    private Long id;
    private LocalDate startDate;
    private LocalDate endDate;
    private int totalInterns;
    private List<InternDTO> interns;

    // 🔹 Convert DTO → Entity
    public Batch toEntity() {
        return Batch.builder()
                .id(this.id)
                .startDate(this.startDate)
                .endDate(this.endDate)
                .build();
    }

    // 🔹 Convert Entity → DTO
    public static BatchDTO fromEntity(Batch batch) {
        return BatchDTO.builder()
                .id(batch.getId())
                .startDate(batch.getStartDate())
                .endDate(batch.getEndDate())
                .totalInterns(batch.getTotalInterns())
                .interns(batch.getInterns() != null
                        ? batch.getInterns().stream().map(InternDTO::fromEntity).collect(Collectors.toList())
                        : null)
                .build();
    }
}
