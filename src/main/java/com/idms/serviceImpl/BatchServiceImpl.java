package com.idms.serviceImpl;

import com.idms.dto.BatchDTO;
import com.idms.entity.Batch;
import com.idms.exception.ResourceNotFoundException;
import com.idms.repository.BatchRepository;
import com.idms.service.BatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class BatchServiceImpl implements BatchService {

    private final BatchRepository batchRepository;

    @Override
    public BatchDTO createBatch(BatchDTO batchDTO) {
        Batch batch = batchDTO.toEntity();
        Batch saved = batchRepository.save(batch);
        return BatchDTO.fromEntity(saved);
    }

    @Override
    public List<BatchDTO> getAllBatches() {
        return batchRepository.findAll()
                .stream()
                .map(BatchDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public BatchDTO getBatchById(Long id) {
        Batch batch = batchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Batch not found with ID: " + id));
        return BatchDTO.fromEntity(batch);
    }
}
