package com.idms.dto;

import com.idms.entity.Intern;
import com.idms.enumClasses.IDCardType;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InternDTO {

    private Long id;
    private String internId;
    private String name;
    private String email;
    private String mobileNumber;
    private IDCardType idCardType;
    private LocalDate dateOfJoining;
    private Long batchId;

    // 🔹 DTO → Entity
    public Intern toEntity() {
        Intern intern = new Intern();
        intern.setId(this.id);
        intern.setInternId(this.internId);
        intern.setName(this.name);
        intern.setEmail(this.email);
        intern.setMobileNumber(this.mobileNumber);
        intern.setIdCardType(this.idCardType);
        intern.setDateOfJoining(this.dateOfJoining);
        // batch is assigned later in service
        return intern;
    }

    // 🔹 Entity → DTO
    public static InternDTO fromEntity(Intern intern) {
        return InternDTO.builder()
                .id(intern.getId())
                .internId(intern.getInternId())
                .name(intern.getName())
                .email(intern.getEmail())
                .mobileNumber(intern.getMobileNumber())
                .idCardType(intern.getIdCardType())
                .dateOfJoining(intern.getDateOfJoining())
                .batchId(intern.getBatch() != null ? intern.getBatch().getId() : null)
                .build();
    }
}
