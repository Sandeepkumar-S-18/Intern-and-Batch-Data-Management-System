package com.idms.serviceImpl;

import com.idms.dto.InternDTO;
import com.idms.entity.Batch;
import com.idms.entity.Intern;
import com.idms.enumClasses.IDCardType;
import com.idms.exception.ResourceNotFoundException;
import com.idms.repository.BatchRepository;
import com.idms.repository.InternRepository;
import com.idms.service.InternService;
import com.idms.util.IDGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class InternServiceImpl implements InternService {

    private final InternRepository internRepository;
    private final BatchRepository batchRepository;

    // 🔹 Add new intern with batch assignment
    @Override
    public InternDTO addIntern(InternDTO internDTO) {

        // Validate duplicates
        internRepository.findAll().forEach(i -> {
            if (i.getEmail().equalsIgnoreCase(internDTO.getEmail()))
                throw new IllegalArgumentException("Email already exists: " + internDTO.getEmail());
            if (i.getMobileNumber().equals(internDTO.getMobileNumber()))
                throw new IllegalArgumentException("Mobile number already exists: " + internDTO.getMobileNumber());
        });

        // Validate batch
        Batch batch = batchRepository.findById(internDTO.getBatchId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Batch not found with ID: " + internDTO.getBatchId()
                ));

        // Generate custom Intern ID
        String internId = IDGenerator.generateInternId(
                internDTO.getIdCardType(),
                internDTO.getDateOfJoining()
        );

        // Map DTO → Entity
        Intern intern = internDTO.toEntity();
        intern.setInternId(internId);
        intern.setBatch(batch); // 🔹 assign batch

        // Save intern
        Intern saved = internRepository.save(intern);

        return InternDTO.fromEntity(saved);
    }

    // 🔹 Update intern (name/email/mobile only)
    @Override
    public InternDTO updateIntern(Long id, InternDTO internDTO) {
        Intern intern = internRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Intern not found with ID: " + id));

        intern.setName(internDTO.getName());
        intern.setEmail(internDTO.getEmail());
        intern.setMobileNumber(internDTO.getMobileNumber());

        Intern updated = internRepository.save(intern);
        return InternDTO.fromEntity(updated);
    }

    // 🔹 Delete intern
    @Override
    public void deleteIntern(Long id) {
        Intern intern = internRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Intern not found with ID: " + id));
        internRepository.delete(intern);
    }

    // 🔹 Get intern by ID
    @Override
    public InternDTO getInternById(Long id) {
        Intern intern = internRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Intern not found with ID: " + id));
        return InternDTO.fromEntity(intern);
    }

    // 🔹 Get all interns
    @Override
    public List<InternDTO> getAllInterns() {
        return internRepository.findAll()
                .stream()
                .map(InternDTO::fromEntity)
                .collect(Collectors.toList());
    }

    // 🔹 Search interns by name or IDCardType
    @Override
    public List<InternDTO> searchInterns(String name, String idCardType) {
        List<Intern> interns;
        if (name != null && !name.isEmpty()) {
            interns = internRepository.findByNameContainingIgnoreCase(name);
        } else if (idCardType != null && !idCardType.isEmpty()) {
            interns = internRepository.findByIdCardType(IDCardType.valueOf(idCardType.toUpperCase()));
        } else {
            interns = internRepository.findAll();
        }
        return interns.stream().map(InternDTO::fromEntity).collect(Collectors.toList());
    }
}
