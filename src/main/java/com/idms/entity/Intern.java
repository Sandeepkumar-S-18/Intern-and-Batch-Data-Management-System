package com.idms.entity;

import com.idms.enumClasses.IDCardType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "interns")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Intern {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "intern_id", unique = true, nullable = false)
    private String internId;   // Example: EMP20241129-001

    @NotBlank(message = "Name cannot be empty")
    @Pattern(regexp = "^[A-Za-z\\s]+$")
    private String name;

    @NotBlank(message = "Email is required")
    @Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[A-Za-z]{2,6}$")
    @Column(unique = true, nullable = false)
    private String email;

    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "^(\\+91[\\-\\s]?)?[6-9]\\d{9}$")
    @Column(length = 15, nullable = false)
    private String mobileNumber;

    @NotNull(message = "ID Card Type is required")
    @Enumerated(EnumType.STRING)
    private IDCardType idCardType;

    @NotNull(message = "Date of joining is required")
    private LocalDate dateOfJoining;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "batch_id")
    private Batch batch;
}
