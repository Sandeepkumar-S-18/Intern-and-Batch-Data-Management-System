package com.idms.service;

import com.idms.dto.BatchDTO;
import java.util.List;

public interface BatchService {
    BatchDTO createBatch(BatchDTO batchDTO);
    List<BatchDTO> getAllBatches();
    BatchDTO getBatchById(Long id);
}
