package com.idms.controller;

import com.idms.dto.InternDTO;
import com.idms.service.InternService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interns")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Allow frontend to access APIs (Angular)
public class InternController {

    private final InternService internService;

    // 🔹 1. Add new intern
    @PostMapping
    public ResponseEntity<InternDTO> addIntern(@Valid @RequestBody InternDTO internDTO) {
        InternDTO createdIntern = internService.addIntern(internDTO);
        return new ResponseEntity<>(createdIntern, HttpStatus.CREATED);
    }

    // 🔹 2. Get all interns
    @GetMapping
    public ResponseEntity<List<InternDTO>> getAllInterns() {
        List<InternDTO> interns = internService.getAllInterns();
        return ResponseEntity.ok(interns);
    }

    // 🔹 3. Get intern by ID
    @GetMapping("/{id}")
    public ResponseEntity<InternDTO> getInternById(@PathVariable Long id) {
        InternDTO intern = internService.getInternById(id);
        return ResponseEntity.ok(intern);
    }

    // 🔹 4. Update intern (name, email, mobile only)
    @PutMapping("/{id}")
    public ResponseEntity<InternDTO> updateIntern(@PathVariable Long id, @Valid @RequestBody InternDTO internDTO) {
        InternDTO updated = internService.updateIntern(id, internDTO);
        return ResponseEntity.ok(updated);
    }

    // 🔹 5. Delete intern
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteIntern(@PathVariable Long id) {
        internService.deleteIntern(id);
        return ResponseEntity.ok("Intern deleted successfully (ID: " + id + ")");
    }

    // 🔹 6. Search interns by name or ID card type
    @GetMapping("/search")
    public ResponseEntity<List<InternDTO>> searchInterns(@RequestParam(required = false) String name, @RequestParam(required = false) String idCardType) {
        List<InternDTO> interns = internService.searchInterns(name, idCardType);
        return ResponseEntity.ok(interns);
    }
}
